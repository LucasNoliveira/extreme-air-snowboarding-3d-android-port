#!/usr/bin/env python3
"""List uncovered (mi>0, ci==0) and partially covered branch lines per source file from JaCoCo XML."""
import sys, re, xml.etree.ElementTree as ET
xmlf, srcdir = sys.argv[1], sys.argv[2]
only = sys.argv[3:] 
t = ET.parse(xmlf)
for sf in t.iter('sourcefile'):
    name = sf.get('name')
    if only and name[:-5] not in only: continue
    src = open(srcdir + '/' + name).read().split('\n')
    miss = [int(l.get('nr')) for l in sf.iter('line') if int(l.get('ci')) == 0 and int(l.get('mi')) > 0]
    part = [int(l.get('nr')) for l in sf.iter('line') if int(l.get('mb')) > 0 and int(l.get('ci')) > 0]
    if not miss and not part: continue
    print("== %s: %d uncovered lines, %d partial-branch lines" % (name, len(miss), len(part)))
    for n in miss: print("  %4d  %s" % (n, src[n-1].strip()[:110]))
    for n in part: print("  %4d~ %s" % (n, src[n-1].strip()[:110]))
