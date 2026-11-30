@echo off

REM compiling everytime before running
javac -d out src/*.java

if %ERRORLEVEL% NEQ 0 (
    echo Error during compilation!
    exit /b %ERRORLEVEL%
)

java -cp out Main
