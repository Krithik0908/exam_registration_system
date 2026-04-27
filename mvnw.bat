@echo off
REM Maven wrapper script for Windows
REM This script calls the installed Maven

setlocal enabledelayedexpansion

set MAVEN_HOME=C:\Users\DELL\.maven\maven-3.9.14
set MAVEN_CMD=%MAVEN_HOME%\bin\mvn.cmd

if not exist "%MAVEN_CMD%" (
    echo ERROR: Maven not found at %MAVEN_CMD%
    exit /b 1
)

"%MAVEN_CMD%" %*
endlocal
