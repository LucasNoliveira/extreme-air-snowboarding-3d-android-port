#!/usr/bin/env python3
"""Generate a deterministic key script: fixed prefix to reach a game mode, then seeded random play."""
import random, re, sys
mode, seed, frames = sys.argv[1], int(sys.argv[2]), int(sys.argv[3])
ev = [(5, 'p', -6), (15, 'p', -6), (25, 'p', 53), (35, 'p', 53)]          # language, sound, splashes
f = 60
menu = {'tutorial': 0, 'career': 1, 'freeride': 2, 'multi': 3}
sub = 0
mm = re.match(r"(tutorial|career|freeride|multi)(\d+)$", mode)                # e.g. career7: pick the 8th entry of the next list
if mm:
    mode, sub = mm.group(1), int(mm.group(2))
if mode in menu:
    ev.append((f, 'p', 53)); f += 10                                         # New game
    for _ in range(menu[mode]):
        ev.append((f, 'p', 56)); f += 3
    ev.append((f, 'p', 53)); f += 10
    for _ in range(sub):
        ev.append((f, 'p', 56)); f += 3
    for _ in range(3):
        ev.append((f, 'p', 53)); f += 10
    keys = [-3, -4, -3, -4, -5, -5, 49, 50, 51, 55, 57, 53, 53, 48, -1, -2, -6]
else:                                                                       # menu fuzz
    keys = [-1, -2, 50, 56, 53, -5, -6, -7, -6, 53, 56, 56, -3, -4, 48, 49]
rnd = random.Random(seed)
held = {}
while f < frames:
    f += rnd.choice([1, 1, 2, 3, 5, 8, 13, 30])
    if rnd.random() < 0.004:
        ev.append((f, 'h', 0)); continue                                    # app sent to background, then resumed
    k = rnd.choice(keys)
    if k in held:
        ev.append((f, 'r', k)); del held[k]
    else:
        ev.append((f, 'p', k))
        if k in (-3, -4, 49, 50, 51) and rnd.random() < 0.9:
            held[k] = 1
        else:
            ev.append((f + rnd.choice([0, 1, 2]), 'r', k))
print(";".join("%d,%s,%d" % e for e in ev))
