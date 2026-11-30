#!/bin/bash

# Clean previous compiled files
rm -rf out

# Create output directory
mkdir -p out

# Compile all Java source files
javac -d out $(find src -name "*.java")

# Stop if compilation fails
if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

echo "Compilation successful!"
