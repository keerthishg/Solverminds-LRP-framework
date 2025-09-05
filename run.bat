@echo off
setlocal enabledelayedexpansion

echo ==========================
echo 1. Generating testng_*.xml
echo ==========================
call mvn exec:java -Dexec.mainClass="commonMethods.TestNgXml"

echo.
echo ==========================
echo 2. Executing generated testng_*.xml in numeric order
echo ==========================

REM Go to directory of the script (project root assumed)
cd /d %~dp0

REM Use PowerShell to get numerically sorted file list
for /f "delims=" %%f in ('powershell -Command "Get-ChildItem -Filter 'testng_*.xml' | Sort-Object { [int]($_.BaseName -replace '[^\d]', '') } | ForEach-Object { $_.Name }"') do (
    echo.
    echo ==========================
    echo Running: %%f
    echo ==========================
    call mvn test -DsuiteXmlFile=%%f
    echo ==========================
    echo Completed: %%f
    echo ==========================
)

echo.
echo All testng_*.xml files executed in correct numeric order.
pause