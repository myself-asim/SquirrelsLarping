
#!/bin/bash

# SquirrelChat - Build and Run Script

PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
SRC_DIR="$PROJECT_DIR/src"
OUT_DIR="$PROJECT_DIR/out"
DRIVER_DIR="$SRC_DIR/drivers"

echo "================================"
echo "       SQUIRRELCHAT"
echo "================================"

# Check JDBC driver
if ! compgen -G "$DRIVER_DIR/*.jar" > /dev/null; then
    echo "[ERROR] JDBC driver not found in src/drivers/"
    exit 1
fi

# Check database password
if [ -z "$SQLSERVER_PASSWORD" ]; then
    echo "[ERROR] SQLSERVER_PASSWORD environment variable is missing."
    echo "Run: export SQLSERVER_PASSWORD='Asim@StrongPass123'"
    exit 1
fi

# Clean previous build
echo "[1/3] Cleaning previous build..."
rm -rf "$OUT_DIR"
mkdir -p "$OUT_DIR"

# Find Java source files
mapfile -t JAVA_FILES < <(find "$SRC_DIR" -name "*.java" -not -path "$DRIVER_DIR/*")

if [ ${#JAVA_FILES[@]} -eq 0 ]; then
    echo "[ERROR] No Java source files found!"
    exit 1
fi

# Compile
echo "[2/3] Compiling Java files..."

if ! javac -cp "$DRIVER_DIR/*" -d "$OUT_DIR" "${JAVA_FILES[@]}"; then
    echo "[ERROR] Compilation failed!"
    exit 1
fi

echo "[SUCCESS] Compilation completed!"

# Run application
echo "[3/3] Starting SquirrelChat..."
java -cp "$OUT_DIR:$DRIVER_DIR/*" gui.LoginFrame
