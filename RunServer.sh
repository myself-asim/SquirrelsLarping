#!/bin/bash

# SquirrelChat - Server Run Script

PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
SRC_DIR="$PROJECT_DIR/src"
OUT_DIR="$PROJECT_DIR/out"
DRIVER_DIR="$SRC_DIR/drivers"

echo "================================"
echo "     SQUIRRELCHAT SERVER"
echo "================================"

if [ -z "$SQLSERVER_PASSWORD" ]; then
    echo "[ERROR] SQLSERVER_PASSWORD environment variable is missing."
    exit 1
fi

mkdir -p "$OUT_DIR"

mapfile -t JAVA_FILES < <(find "$SRC_DIR" -name "*.java" -not -path "$DRIVER_DIR/*")
javac -cp "$DRIVER_DIR/*" -d "$OUT_DIR" "${JAVA_FILES[@]}" || exit 1

java -cp "$OUT_DIR:$DRIVER_DIR/*" server.ChatServer
