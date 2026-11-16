#!/bin/sh
# usage: JACOCO=<dir with jacocoagent.jar and jacococli.jar> cov.sh [seeds] [frames]
# Line/branch coverage that the suite achieves on the rewritten game (which code the comparison exercised).
H="$(cd "$(dirname "$0")" && pwd)"; T="$H/../tools"
SRC="$H/../../android/app/src/main/java"
MAINCLASS=com.digitalchocolate.eas3d.ExtremeAirSnowboarding3D
SEEDS=${1:-4}; FRAMES=${2:-8000}
[ -f "$JACOCO/jacocoagent.jar" ] || { echo "set JACOCO to the folder holding jacocoagent.jar / jacococli.jar"; exit 2; }
for d in covraw cov; do [ -d "$H/out/$d" ] && find "$H/out/$d" -type f -delete; mkdir -p "$H/out/$d"; done
rm -f "$H/out/cov.exec" "$H/out/rms_c"
javac --release 8 -g -nowarn -cp "$H/out/platform" -d "$H/out/covraw" "$SRC"/com/digitalchocolate/eas3d/*.java 2>&1 | grep -v "Picked up\|^Note\|warning"
python3 "$T/patchsys.py" "$H/out/covraw" "$H/out/cov"
cd "$H"
./sessions.sh $SEEDS | while read m s save; do
  [ "$save" = unlocked ] && cp out/rms_unlocked out/rms_c
  K=$(python3 genkeys.py $m $s $FRAMES)
  java -Xverify:none -Dhx.rms=out/rms_c -Dhx.main=$MAINCLASS -javaagent:$JACOCO/jacocoagent.jar=destfile=out/cov.exec,append=true \
       -cp out/platform:out/cov:out/res hx.Main /dev/null $FRAMES "40,55,33,70,41,25,90" "$K" >/dev/null 2>&1
done
java -jar $JACOCO/jacococli.jar report out/cov.exec --classfiles out/cov --sourcefiles "$SRC" --xml out/cov.xml --csv out/cov.csv >/dev/null 2>&1
python3 - <<'PY'
import csv
rows=list(csv.DictReader(open('out/cov.csv')))
tl=sum(int(r['LINE_MISSED'])+int(r['LINE_COVERED']) for r in rows); cl=sum(int(r['LINE_COVERED']) for r in rows)
tb=sum(int(r['BRANCH_MISSED'])+int(r['BRANCH_COVERED']) for r in rows); cb=sum(int(r['BRANCH_COVERED']) for r in rows)
print("coverage: lines %d/%d (%.1f%%), branches %d/%d (%.1f%%)"%(cl,tl,100.0*cl/tl,cb,tb,100.0*cb/tb))
for r in sorted(rows,key=lambda r:-int(r['LINE_MISSED'])):
    print("  %-28s lines %4d/%4d  branches %4d/%4d"%(r['CLASS'],int(r['LINE_COVERED']),int(r['LINE_MISSED'])+int(r['LINE_COVERED']),int(r['BRANCH_COVERED']),int(r['BRANCH_MISSED'])+int(r['BRANCH_COVERED'])))
PY
