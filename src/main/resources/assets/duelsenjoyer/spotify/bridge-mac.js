// DuelsEnjoyer Spotify bridge (macOS, JavaScript for Automation: osascript -l JavaScript bridge-mac.js [-AnyApp]).
// Polls the Spotify app (with -AnyApp also Apple Music) every 250 ms through its AppleScript dictionary and prints one
// JSON line per poll to stdout: {"s":"raw", title, artist, album, playing, pos, dur, at, coverUrl, app}. The game turns
// the polled positions into a stable timeline (SpotifyBridge.Anchor). Nothing is sent anywhere; no account or login.
// The apps are never launched by this script (running() is checked first). Commands are sent by the game itself.
//
// Other lines: {"s":"none"} (no player running), {"s":"denied"} (macOS Automation permission refused),
// {"s":"error"} (a failed poll; the game keeps its last state). A closed stdout (game gone) ends the script.
ObjC.import('Foundation');
ObjC.import('stdlib');

function run(argv) {
   var anyApp = argv.indexOf('-AnyApp') >= 0;
   var out = $.NSFileHandle.fileHandleWithStandardOutput;
   var apps = {};
   var meta = null, metaId = null, metaAt = 0;

   function emit(o) {
      try {
         var s = $.NSString.alloc.initWithUTF8String(JSON.stringify(o) + '\n');
         out.writeData(s.dataUsingEncoding($.NSUTF8StringEncoding));
      } catch (e) {
         $.exit(0);
      }
   }

   function app(name) {
      if (!(name in apps)) {
         try {
            apps[name] = Application(name);
         } catch (e) {
            apps[name] = null; // not installed
         }
      }
      return apps[name];
   }

   function running(name) {
      var a = app(name);
      try {
         return a !== null && a.running() ? a : null;
      } catch (e) {
         return null;
      }
   }

   function poll() {
      var name = 'Spotify';
      var a = running('Spotify');
      if (a === null && anyApp) {
         name = 'Music';
         a = running('Music');
      }
      if (a === null) {
         return { s: 'none' };
      }
      var state = String(a.playerState());
      if (state === 'stopped') {
         return { s: 'none' };
      }
      var t0 = Date.now();
      var pos = Number(a.playerPosition()) || 0;
      var t1 = Date.now();
      var t = a.currentTrack;
      var id = name + ':' + (name === 'Spotify' ? t.id() : t.persistentID());
      if (meta === null || id !== metaId || t1 - metaAt > 2000) {
         var dur = Number(t.duration()) || 0;
         meta = {
            title: String(t.name() || ''),
            artist: String(t.artist() || ''),
            album: String(t.album() || ''),
            // Spotify: ms, Music: seconds
            dur: name === 'Spotify' ? Math.round(dur) : Math.round(dur * 1000),
            art: name === 'Spotify' ? String(t.artworkUrl() || '') : ''
         };
         metaId = id;
         metaAt = t1;
      }
      return {
         s: 'raw', app: name, title: meta.title, artist: meta.artist, album: meta.album,
         playing: state === 'playing', pos: Math.round(pos * 1000), dur: meta.dur,
         at: Math.round((t0 + t1) / 2), now: t1, coverUrl: meta.art
      };
   }

   while (true) {
      var o;
      try {
         o = poll();
      } catch (e) {
         var msg = String(e);
         // -1743: the user refused (or has not yet allowed) Automation access to the app
         o = msg.indexOf('-1743') >= 0 || /not allowed|not authori[sz]ed/i.test(msg) ? { s: 'denied' } : { s: 'error' };
         meta = null;
      }
      emit(o);
      delay(0.25);
   }
}
