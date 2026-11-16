#!/bin/sh
# usage: setup.sh <original-game.jar>
# Prepares the reference side of the differential test: unpacks the original JAR, redirects its
# clock/random/thread calls to deterministic stand-ins (test only) and builds the headless platform.
set -e
H="$(cd "$(dirname "$0")" && pwd)"; T="$H/../tools"
[ -f "$1" ] || { echo "usage: setup.sh <original-game.jar>"; exit 2; }
JAR="$(cd "$(dirname "$1")" && pwd)/$(basename "$1")"
mkdir -p "$H/out"
for d in jar orig res platform; do [ -d "$H/out/$d" ] && find "$H/out/$d" -type f -delete; mkdir -p "$H/out/$d"; done
(cd "$H/out/jar" && unzip -q -o "$JAR")
python3 "$T/patchsys.py" "$H/out/jar" "$H/out/orig"
find "$H/out/jar" -maxdepth 1 -type f ! -name "*.class" -exec cp {} "$H/out/res/" \;
javac -nowarn -d "$H/out/platform" $(find "$H/src" -name "*.java")
java -cp "$H/out/platform" hx.MkRms "$H/out/rms_unlocked"
echo "setup done: $(ls "$H/out/orig" | wc -l) original classes, $(ls "$H/out/res" | wc -l) resources"
