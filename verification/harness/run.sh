#!/bin/sh
# usage: run.sh <classes-dir> <trace-out> <frames> <keyscript>     (env: RMS=<save file>, MAIN=<midlet class>, SIZE=<w>x<h>)
cd "$(dirname "$0")"
java -Xverify:none ${RMS:+-Dhx.rms=$RMS} ${MAIN:+-Dhx.main=$MAIN} ${SIZE:+-Dhx.w=${SIZE%x*} -Dhx.h=${SIZE#*x}} -cp out/platform:$1:out/res hx.Main $2 $3 "40,55,33,70,41,25,90" "$4" 2>&1 | grep -v "Picked up\|Xverify"
