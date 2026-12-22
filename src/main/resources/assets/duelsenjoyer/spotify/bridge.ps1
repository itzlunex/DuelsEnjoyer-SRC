# DuelsEnjoyer Spotify bridge (Windows PowerShell 5.1).
# Reads the "now playing" state of the Spotify desktop app from the Windows media controls (GSMTC) and prints one
# compact JSON line per change to stdout. Nothing is sent anywhere; no account or login is involved.
#
# stdin commands (one per line): toggle | next | prev | quit. EOF on stdin (game closed) ends the script.
#
# Timing: Spotify only refreshes the GSMTC timeline on play / pause / seek / track change and about every 4.5 s while
# playing, as (Position, LastUpdatedTime) with LastUpdatedTime in UTC wall clock. The game interpolates
# pos + (now - at) itself, so the poll rate only decides how fast a seek / pause / track change is noticed: the cheap
# timeline + playback calls are polled every 100 ms, the media properties (async) once per second and immediately
# whenever the timeline or the play state changed (track changes). Unchanged state is repeated every 3 s as keep-alive.
#
# Exit codes: 0 = quit / stdin closed / unsupported, 2 = media manager unavailable, 3 = too many consecutive errors.
# The game restarts the helper (with backoff) whenever it exits or stops sending lines.
param(
   [string]$CoverPath = "",
   [switch]$AnyApp
)

$ErrorActionPreference = 'Stop'
[Console]::OutputEncoding = New-Object System.Text.UTF8Encoding($false)
[Console]::InputEncoding = New-Object System.Text.UTF8Encoding($false)

function Out-Json([string]$json) {
   [Console]::Out.WriteLine($json)
   [Console]::Out.Flush()
}

try {
   Add-Type -AssemblyName System.Runtime.WindowsRuntime
   $null = [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager, Windows.Media.Control, ContentType = WindowsRuntime]
   $null = [Windows.Storage.Streams.IRandomAccessStreamWithContentType, Windows.Storage.Streams, ContentType = WindowsRuntime]
   $null = [Windows.Storage.Streams.IInputStream, Windows.Storage.Streams, ContentType = WindowsRuntime]
} catch {
   # the WinRT media API does not exist on this system: final
   Out-Json '{"s":"unsupported"}'
   exit 0
}

$asTaskGeneric = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object {
   $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -eq 'IAsyncOperation`1'
})[0]

# The thumbnail stream is a WinRT COM object: PowerShell 5.1 cannot pick an AsStreamForRead overload for it on its own
# ("no overload for 1 argument"), so the IInputStream overload is resolved once and invoked through reflection.
$asStreamForRead = [System.IO.WindowsRuntimeStreamExtensions].GetMethod('AsStreamForRead', [Type[]]@([Windows.Storage.Streams.IInputStream]))

function Await($op, [Type]$type, [int]$ms = 3000) {
   $task = $asTaskGeneric.MakeGenericMethod($type).Invoke($null, @($op))
   if (-not $task.Wait($ms)) { throw 'timeout' }
   return $task.Result
}

$managerType = [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager]
$propsType = [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionMediaProperties]
$streamType = [Windows.Storage.Streams.IRandomAccessStreamWithContentType]
$epoch = [DateTimeOffset]::FromUnixTimeMilliseconds(0)

function Get-Manager {
   for ($i = 0; $i -lt 3; $i++) {
      try { return Await ($managerType::RequestAsync()) $managerType 5000 } catch { Start-Sleep -Milliseconds 500 }
   }
   return $null
}

$manager = Get-Manager
if ($null -eq $manager) {
   # transient (system busy, media service restarting): the game retries
   Out-Json '{"s":"error"}'
   exit 2
}

function Find-Session {
   foreach ($s in $manager.GetSessions()) {
      if ($s.SourceAppUserModelId -like '*Spotify*') { return $s }
   }
   if ($AnyApp) { return $manager.GetCurrentSession() }
   return $null
}

# Returns the raw cover bytes (PNG / JPEG / ...) or $null when there is no thumbnail (yet).
function Read-Cover($props) {
   if ($null -eq $props.Thumbnail -or $null -eq $asStreamForRead) { return $null }
   $stream = $null; $net = $null; $ms = $null
   try {
      $stream = Await ($props.Thumbnail.OpenReadAsync()) $streamType
      $net = $asStreamForRead.Invoke($null, @($stream))
      $ms = New-Object System.IO.MemoryStream
      $net.CopyTo($ms) # reads to the end of the stream, whatever its size
      if ($ms.Length -lt 32) { return $null }
      return ,$ms.ToArray()
   } catch {
      return $null
   } finally {
      # the WinRT stream is a __ComObject without a visible Dispose(); closing the .NET wrapper closes it too
      try { if ($ms) { $ms.Dispose() } } catch { }
      try { if ($net) { $net.Dispose() } } catch { }
      try { if ($stream -is [System.IDisposable]) { ([System.IDisposable]$stream).Dispose() } } catch { }
   }
}

# Writes to a temp file and moves it into place, so the game never reads a half-written cover.
function Write-Cover([byte[]]$bytes) {
   try {
      $tmp = $CoverPath + '.tmp'
      [System.IO.File]::WriteAllBytes($tmp, $bytes)
      Move-Item -LiteralPath $tmp -Destination $CoverPath -Force
      return $true
   } catch {
      return $false
   }
}

function Test-SameBytes($a, $b) {
   if ($null -eq $a -or $null -eq $b -or $a.Length -ne $b.Length) { return $false }
   for ($i = 0; $i -lt $a.Length; $i += 61) { if ($a[$i] -ne $b[$i]) { return $false } }
   return $true
}

# JSON string literal (ConvertTo-Json is slow and only needed for strings)
function Q([string]$v) {
   if ($null -eq $v) { return '""' }
   return ($v | ConvertTo-Json -Compress)
}

$sw = [System.Diagnostics.Stopwatch]::StartNew()
$session = $null
$sessionAt = -1000000
$props = $null
$propsAt = -1000000
$lastTl = ''
$lastKey = $null
$coverId = 0
$coverTries = 0
$hasCover = $false
$lastCoverBytes = $null
$lastState = ''
$lastOut = -1000000
$errors = 0
$coverAt = -1000000
$reader = New-Object System.IO.StreamReader([Console]::OpenStandardInput(), (New-Object System.Text.UTF8Encoding($false)))
$readTask = $reader.ReadLineAsync()

while ($true) {
   # ---- commands from the game (non-blocking)
   if ($readTask.IsCompleted) {
      $cmd = $null
      try { $cmd = $readTask.Result } catch { exit 0 }
      if ($null -eq $cmd -or $cmd -eq 'quit') { exit 0 }
      try {
         $s = Find-Session
         if ($s) {
            switch ($cmd.Trim()) {
               'toggle' { $null = Await ($s.TryTogglePlayPauseAsync()) ([bool]) }
               'next' { $null = Await ($s.TrySkipNextAsync()) ([bool]) }
               'prev' { $null = Await ($s.TrySkipPreviousAsync()) ([bool]) }
            }
         }
      } catch { }
      $readTask = $reader.ReadLineAsync()
      $propsAt = -1000000 # re-read everything right away
   }

   $now = $sw.ElapsedMilliseconds
   $out = $null
   try {
      # the session list is only re-read every 2 s (also while there is none; at once after an error):
      # GetSessions allocates COM objects, 10 Hz for hours while Spotify is closed would add up
      if ($now - $sessionAt -ge 2000) {
         $session = Find-Session
         $sessionAt = $now
      }
      $s = $session
      if ($null -eq $s) {
         $lastKey = $null
         $props = $null
         $out = '{"s":"none"}'
      } else {
         $info = $s.GetPlaybackInfo()
         $tl = $s.GetTimelineProperties()
         # wall clock time of this poll (the game estimates when a play / pause happened from it)
         $polled = [DateTimeOffset]::UtcNow.ToUnixTimeMilliseconds()
         $playing = ($info.PlaybackStatus.ToString() -eq 'Playing')
         $updated = $tl.LastUpdatedTime
         $at = if ($updated -gt $epoch) { $updated.ToUnixTimeMilliseconds() } else { [DateTimeOffset]::UtcNow.ToUnixTimeMilliseconds() }
         $pos = [long]$tl.Position.TotalMilliseconds
         $dur = [long]($tl.EndTime - $tl.StartTime).TotalMilliseconds
         $tlKey = "$pos|$at|$dur|$playing"
         $changed = $tlKey -ne $lastTl
         $lastTl = $tlKey
         # media properties: once per second, and at once when the timeline / play state changed (track change)
         if ($null -eq $props -or $changed -or $now - $propsAt -ge 1000) {
            $props = Await ($s.TryGetMediaPropertiesAsync()) $propsType
            $propsAt = $now
         }
         $key = '' + $props.Title + [char]1 + $props.Artist + [char]1 + $props.AlbumTitle
         if ($key -ne $lastKey) {
            $lastKey = $key
            $coverTries = 0
            $hasCover = $false
            $coverAt = -1000000
         }
         # The thumbnail often arrives a moment after the title, and right after a track change Spotify may still
         # hand out the previous cover: retry about every 0.5 s for 10 s, then every 5 s, until one arrives.
         if (-not $hasCover -and $CoverPath -ne '' -and $now - $coverAt -ge $(if ($coverTries -lt 20) { 450 } else { 5000 })) {
            $coverAt = $now
            $coverTries++
            $bytes = Read-Cover $props
            if ($null -ne $bytes) {
               # identical to the previous track's cover: probably stale, give the new one ~1.5 s to show up
               $stale = ($coverTries -le 3) -and (Test-SameBytes $bytes $lastCoverBytes)
               if (-not $stale -and (Write-Cover $bytes)) {
                  $hasCover = $true
                  $coverId++
                  $lastCoverBytes = $bytes
               }
            }
         }
         $state = "$key|$tlKey|$hasCover|$coverId"
         if ($state -ne $lastState -or $now - $lastOut -ge 3000) {
            $out = '{"s":"ok","app":' + (Q ('' + $s.SourceAppUserModelId)) + ',"title":' + (Q ('' + $props.Title)) +
               ',"artist":' + (Q ('' + $props.Artist)) + ',"album":' + (Q ('' + $props.AlbumTitle)) +
               ',"playing":' + $(if ($playing) { 'true' } else { 'false' }) + ',"pos":' + $pos + ',"dur":' + $dur + ',"at":' + $at +
               ',"cover":' + $(if ($hasCover) { Q $CoverPath } else { '""' }) + ',"coverId":' + $coverId +
               ',"now":' + $polled + '}'
            $lastState = $state
         }
      }
      $errors = 0
   } catch {
      $errors++
      $session = $null
      $sessionAt = -1000000
      $props = $null
      if ($errors -eq 10) {
         # the media manager itself may be stale (media service / explorer restarted): get a new one
         $m = Get-Manager
         if ($null -ne $m) { $manager = $m }
      }
      if ($errors -ge 40) { Out-Json '{"s":"error"}'; exit 3 }
      $out = '{"s":"error"}'
   }
   if ($null -ne $out) {
      if ($out -ne $lastState -or $now - $lastOut -ge 3000 -or $out.StartsWith('{"s":"ok"')) {
         Out-Json $out
         $lastOut = $now
         if (-not $out.StartsWith('{"s":"ok"')) { $lastState = $out }
      }
   }
   Start-Sleep -Milliseconds 100
}
