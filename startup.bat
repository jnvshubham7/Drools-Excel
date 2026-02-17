@echo off
REM Drools Excel Learning Project - Windows Startup Script

cls
echo ================================================
echo  Drools Excel - Loan Decision Engine
echo  Learning Edition for Drools 7.73
echo ================================================
echo.

echo Checking Java installation...
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java not found! Please install Java 11 or higher.
    pause
    exit /b 1
)

echo Java found! Proceeding with build...
echo.

echo [1/3] Cleaning previous builds...
call gradlew clean

echo.
echo [2/3] Building the project...
call gradlew build -x test

if errorlevel 1 (
    echo ERROR: Build failed!
    pause
    exit /b 1
)

echo.
echo [3/3] Starting the application...
echo.
echo The application will start on: http://localhost:8080
echo Press Ctrl+C to stop the server
echo.
pause

call gradlew bootRun

pause
