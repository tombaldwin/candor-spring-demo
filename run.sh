#!/usr/bin/env bash
# Compile the layered service and run candor's architecture gate over it.
# Needs a JDK and jbang (https://jbang.dev). No Spring install — see the README.
set -e
cd "$(dirname "$0")"
mkdir -p build/classes
javac -d build/classes $(find src -name '*.java')

echo "── candor gate · architecture policy (arch.policy) ───────────────────"
jbang candor@tombaldwin/candor-java build/classes --policy arch.policy || true

echo
echo "── why review misses it · the call path to the network ──────────────"
jbang candor@tombaldwin/candor-java build/classes --json /tmp/candor-demo.json >/dev/null 2>&1
jbang candor@tombaldwin/candor-java path /tmp/candor-demo.json priceGBP Net
