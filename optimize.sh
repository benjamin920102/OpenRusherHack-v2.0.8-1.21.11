#!/usr/bin/env bash
set -euo pipefail
input=$(realpath "${1:?usage: bash optimize.sh baseline.jar}")
cd -- "$(dirname -- "$0")"
mkdir -p build/tools optimized-output
exports=(--add-exports java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED --add-exports java.base/jdk.internal.org.objectweb.asm.util=ALL-UNNAMED --add-exports java.base/jdk.internal.org.objectweb.asm.tree=ALL-UNNAMED --add-exports java.base/jdk.internal.org.objectweb.asm.tree.analysis=ALL-UNNAMED)
javac "${exports[@]}" -encoding UTF-8 -d build/tools tools/*.java
java -Xmx3g "${exports[@]}" -cp build/tools Optimizer "$input" optimized-output/RusherHack-Optimized.jar optimized-output
java -Xmx3g "${exports[@]}" -cp build/tools Audit "$input" optimized-output/RusherHack-Optimized.jar | tee optimized-output/audit.txt
