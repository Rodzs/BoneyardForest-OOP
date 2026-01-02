@echo off
setlocal
set JAVA_HOME=C:\Program Files\Java\jdk-25
set PATH=%JAVA_HOME%\bin;%PATH%

cd /d "%~dp0"
echo Compiling Java files...
javac -d bin -sourcepath src src\main\*.java src\entities\*.java src\gamestates\*.java src\Inputs\*.java src\levels\*.java src\objects\*.java src\ui\*.java src\utils\*.java src\audio\*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b %errorlevel%
)

echo Compilation successful!
echo Running game...
java -cp "bin;res" main.Main
