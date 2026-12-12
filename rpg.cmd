@echo off
setlocal enabledelayedexpansion

set "CMD=%~1"
if "%CMD%"=="" set "CMD=run"

if /I "%CMD%"=="clean" (
    if exist target rmdir /s /q target
    echo [rpg] target removido.
    exit /b 0
)

if /I "%CMD%"=="build" (
    call :do_build
    exit /b !errorlevel!
)

if /I "%CMD%"=="run" (
    call :do_build
    if errorlevel 1 exit /b 1
    chcp 65001 >nul
    java --enable-native-access=ALL-UNNAMED -Dfile.encoding=UTF-8 -cp "target\classes;src\main\resources;lib\*" Main
    exit /b !errorlevel!
)

echo Uso: rpg [run^|build^|clean]
exit /b 1

:do_build
if not exist target\classes mkdir target\classes
set "SOURCES="
for /r src\main\java %%f in (*.java) do (
    set "SOURCES=!SOURCES! "%%f""
)
javac --release 25 -encoding UTF-8 -cp "lib\*" -d target\classes !SOURCES!
if errorlevel 1 (
    echo [rpg] Erro na compilacao.
    exit /b 1
)
exit /b 0
