#!/bin/sh
# Prints the session list of the differential suite: "<mode> <seed> <save>"
#   save=chain    -> saves persist from the previous session (first launch, later launches)
#   save=unlocked -> starts from a fixture save with every level open
SEEDS=${1:-3}
for s in $(seq 1 $SEEDS); do for m in tutorial career freeride multi menu; do echo "$m $s chain"; done; done
for n in 0 1 2 3 4 5 6 7 8 9 10 11; do echo "career$n $((n+20)) unlocked"; done
for n in 0 1 2 3 4 5; do echo "freeride$n $((n+40)) unlocked"; echo "multi$n $((n+60)) unlocked"; done
