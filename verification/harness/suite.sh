#!/bin/sh
# usage: suite.sh [seeds] [frames]        (run setup.sh <original.jar> once before)
# Differential suite: compiles the rewritten game source of the Android project, then runs the
# ORIGINAL bytecode and the rewrite with the same clock, the same scripted/random input and the same
# saves, and requires every platform call (drawing, 3D matrices, sound, saves) to be identical.
H="$(cd "$(dirname "$0")" && pwd)"; T="$H/../tools"
SRC="$H/../../android/app/src/main/java/com/digitalchocolate/eas3d"
MAINCLASS=com.digitalchocolate.eas3d.ExtremeAirSnowboarding3D
SEEDS=${1:-4}; FRAMES=${2:-8000}
[ -d "$H/out/orig" ] || { echo "run setup.sh <original.jar> first"; exit 2; }
for d in newraw new; do [ -d "$H/out/$d" ] && find "$H/out/$d" -type f -delete; mkdir -p "$H/out/$d"; done
javac --release 8 -nowarn -cp "$H/out/platform" -d "$H/out/newraw" "$SRC"/*.java 2>&1 | grep -v "Picked up\|^Note\|warning"
python3 "$T/patchsys.py" "$H/out/newraw" "$H/out/new"
pass=0; fail=0; total=0
"$H/sessions.sh" $SEEDS > "$H/out/sessions.txt"
rm -f "$H/out/rms_o" "$H/out/rms_n"
while read m s save; do
    if [ "$save" = unlocked ]; then cp "$H/out/rms_unlocked" "$H/out/rms_o"; cp "$H/out/rms_unlocked" "$H/out/rms_n"; fi
    K=$(python3 "$H/genkeys.py" $m $s $FRAMES)
    ( RMS=out/rms_o "$H/run.sh" out/orig out/o.trace $FRAMES "$K" >/dev/null ) &
    ( MAIN=$MAINCLASS RMS=out/rms_n "$H/run.sh" out/new out/n.trace $FRAMES "$K" >/dev/null ) &
    wait
    n=$(wc -l < "$H/out/o.trace"); total=$((total+n))
    if [ "$n" -gt 0 ] && cmp -s "$H/out/o.trace" "$H/out/n.trace"; then pass=$((pass+1));
    else fail=$((fail+1)); echo "DIFF $m seed $s:"; diff "$H/out/o.trace" "$H/out/n.trace" | head -6 | cut -c1-220; fi
done < "$H/out/sessions.txt"
rm -f "$H/out/o.trace" "$H/out/n.trace"
echo "suite: $pass sessions identical, $fail different, $total platform events compared"
[ $fail = 0 ]
