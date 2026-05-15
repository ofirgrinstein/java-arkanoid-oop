@echo off
setlocal

if not defined ANT_HOME (
    set "ANT_HOME=C:\Users\ofgr4\apache-ant-1.10.13-bin\apache-ant-1.10.13"
)

set "JAVA_CMD=java"
if exist "C:\Program Files\Java\jdk-17\bin\java.exe" (
    set "JAVA_CMD=C:\Program Files\Java\jdk-17\bin\java.exe"
) else if defined JAVA_HOME (
    if exist "%JAVA_HOME%\bin\java.exe" (
        set "JAVA_CMD=%JAVA_HOME%\bin\java.exe"
    )
)

"%JAVA_CMD%" -classpath "%ANT_HOME%\lib\ant-launcher.jar" "-Dant.home=%ANT_HOME%" org.apache.tools.ant.launch.Launcher %*

endlocal
