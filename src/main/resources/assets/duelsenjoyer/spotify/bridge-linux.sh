#!/bin/sh
# DuelsEnjoyer Spotify bridge (Linux / BSD, MPRIS over the D-Bus session bus). POSIX sh, no bashisms.
# Polls the "now playing" state of the Spotify desktop app every 250 ms and prints ONE raw line per poll to stdout;
# the game parses it and turns the polled positions into a stable timeline (SpotifyBridge.Anchor). Nothing is sent
# anywhere; no account or login is involved. Commands (play/pause, next, previous) are sent by the game itself.
#
# Arguments: <mode> <players> <parent pid>
#   mode     playerctl | gdbus | dbus-send (the game picks the first one found on PATH)
#   players  playerctl player list, e.g. "spotify" or "spotify,%any"
#   parent   pid of the game: the script ends as soon as it is gone (or stdout is closed)
#
# Output: "none" (no player), or "<mode>" + 0x1F + the raw answer of the tool (newlines folded to spaces).
mode="$1"
players="${2:-spotify}"
parent="$3"
US=$(printf '\037')
FMT="{{status}}${US}{{position}}${US}{{mpris:length}}${US}{{title}}${US}{{artist}}${US}{{album}}${US}{{mpris:artUrl}}${US}{{playerName}}"
DEST=org.mpris.MediaPlayer2.spotify

nap() {
   sleep 0.25 2>/dev/null || sleep 1
}

emit() {
   # a closed pipe (game gone) ends the script
   printf '%s\n' "$1" || exit 0
}

while :; do
   if [ -n "$parent" ] && ! kill -0 "$parent" 2>/dev/null; then
      exit 0
   fi
   out=""
   case "$mode" in
      playerctl)
         out=$(playerctl -p "$players" metadata --format "$FMT" 2>/dev/null | tr '\n\r' '  ')
         ;;
      gdbus)
         out=$(gdbus call --session --timeout 2 --dest "$DEST" --object-path /org/mpris/MediaPlayer2 \
            --method org.freedesktop.DBus.Properties.GetAll org.mpris.MediaPlayer2.Player 2>/dev/null | tr '\n\r' '  ')
         ;;
      dbus-send)
         out=$(dbus-send --session --print-reply --reply-timeout=2000 --dest="$DEST" /org/mpris/MediaPlayer2 \
            org.freedesktop.DBus.Properties.GetAll string:org.mpris.MediaPlayer2.Player 2>/dev/null | tr '\n\r\t' '   ')
         ;;
      *)
         emit '{"s":"unsupported"}'
         exit 0
         ;;
   esac
   case "$out" in
      *[!\ ]*) emit "$mode$US$out" ;;
      *) emit "none" ;;
   esac
   nap
done
