#!/bin/bash

# Drools Excel Learning Project - Unix/Linux/Mac Startup Script

clear

echo "================================================"
echo " Drools Excel - Loan Decision Engine"
echo " Learning Edition for Drools 7.73"
echo "================================================"
echo ""

echo "Checking Java installation..."
java -version 2>&1 | grep -q "version"
if [ $? -ne 0 ]; then
    echo "ERROR: Java not found! Please install Java 11 or higher."
    read -p "Press any key to exit..."
    exit 1
fi

echo "Java found! Proceeding with build..."
echo ""

echo "[1/3] Cleaning previous builds..."
chmod +x gradlew
./gradlew clean

echo ""
echo "[2/3] Building the project..."
./gradlew build -x test

if [ $? -ne 0 ]; then
    echo "ERROR: Build failed!"
    read -p "Press any key to exit..."
    exit 1
fi

echo ""
echo "[3/3] Starting the application..."
echo ""
echo "The application will start on: http://localhost:8080"
echo "Press Ctrl+C to stop the server"
echo ""

./gradlew bootRun
