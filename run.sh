#!/bin/bash
# Compile and run Library Management System
mkdir -p bin
javac -d bin src/*.java
if [ $? -eq 0 ]; then
    echo "Compilation successful. Launching Library Management System..."
    java -cp bin Main
else
    echo "Compilation failed."
fi
