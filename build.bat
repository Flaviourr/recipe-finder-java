@echo off
echo Building Recipe Finder...
mkdir bin 2>nul
javac -d bin src\main\java\com\recipefinder\*.java
if %errorlevel% equ 0 (
    echo ? Build successful!
    echo.
    echo Running program...
    echo =================================
    java -cp bin com.recipefinder.Main
    pause
) else (
    echo ? Build failed!
    echo Please install Java JDK from:
    echo https://adoptium.net/
    pause
)
