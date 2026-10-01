@echo off

if "%~1"=="" (
    echo Usage:
    echo hydrogen_helper build Main.java
    echo hydrogen_helper run Main.java
    exit /b 1
)

if /i "%~1"=="build" goto build
if /i "%~1"=="run" goto run

echo ERROR : Unknown command
exit /b 1

:build
if "%~2"=="" (
    echo ERROR : Missing file
    exit /b 1
)

set "file=%~2"
set "file_path=src\%file%"

if not exist "%file_path%" (
    echo ERROR : File doesn't exist
    exit /b 1
)

if /i not "%file:~-5%"==".java" (
    echo ERROR : Invalid document type
    exit /b 1
)

javac "%file_path%"
exit /b %errorlevel%

:run
if "%~2"=="" (
    echo ERROR : Missing file
    exit /b 1
)

set "file=%~2"
set "file_path=src\%file%"

if not exist "%file_path%" (
    echo ERROR : File doesn't exist
    exit /b 1
)

if /i not "%file:~-5%"==".java" (
    echo ERROR : Invalid document type
    exit /b 1
)

javac "%file_path%"
if errorlevel 1 exit /b 1

set "classname=%~n2"

java -cp src %classname%