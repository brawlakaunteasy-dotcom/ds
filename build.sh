#!/usr/bin/env bash
# Builds ExAntiBotFillter as a Java-8 bytecode plugin JAR.
# The output JAR contains ONLY the plugin classes and plugin.yml.
# Bukkit / Spigot API stubs in stubs/ are used at compile time only.
#
# Output: dist/ExAntiBotFillter-1.0.0.jar
set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"
STUBS_DIR="$ROOT/stubs"
SRC_DIR="$ROOT/src/main/java"
RES_DIR="$ROOT/src/main/resources"
BUILD_DIR="$ROOT/build"
DIST_DIR="$ROOT/dist"
JAR_NAME="ExAntiBotFillter-1.0.0.jar"

rm -rf "$BUILD_DIR" "$DIST_DIR"
mkdir -p "$BUILD_DIR/stubs" "$BUILD_DIR/plugin" "$DIST_DIR"

echo "[1/4] Compiling Bukkit/Spigot API stubs (compile-time only)..."
find "$STUBS_DIR" -name '*.java' > "$BUILD_DIR/stub-sources.txt"
javac --release 8 -d "$BUILD_DIR/stubs" @"$BUILD_DIR/stub-sources.txt"

echo "[2/4] Compiling plugin sources (Java 8 bytecode)..."
find "$SRC_DIR" -name '*.java' > "$BUILD_DIR/plugin-sources.txt"
javac --release 8 \
    -cp "$BUILD_DIR/stubs" \
    -d "$BUILD_DIR/plugin" \
    @"$BUILD_DIR/plugin-sources.txt"

echo "[3/4] Copying resources..."
cp -r "$RES_DIR/." "$BUILD_DIR/plugin/"

echo "[4/4] Packaging JAR..."
( cd "$BUILD_DIR/plugin" && jar --create --file "$DIST_DIR/$JAR_NAME" . )

echo
echo "Built: $DIST_DIR/$JAR_NAME"
ls -lh "$DIST_DIR/$JAR_NAME"
echo
echo "Bytecode major versions present in JAR (52 = Java 8):"
( cd "$BUILD_DIR/plugin" && find . -name '*.class' -exec sh -c '
    f="$1"
    mv=$(od -An -j6 -N2 -tu2 "$f" | tr -d " ")
    echo "$mv  $f"
' _ {} \; ) | sort -u | awk '{print $1}' | sort -u
