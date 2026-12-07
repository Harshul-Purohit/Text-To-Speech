@echo off
setlocal EnableDelayedExpansion

if not defined JAVA_HOME (
    if exist "C:\Program Files\Java\jdk-25\bin\java.exe" (
        set "JAVA_HOME=C:\Program Files\Java\jdk-25"
    )
)

set "WRAPPER_DIR=%~dp0.mvn\wrapper"
set "PROPS_FILE=%WRAPPER_DIR%\maven-wrapper.properties"
set "MAVEN_USER_HOME=%USERPROFILE%\.m2"
set "DIST_DIR=%MAVEN_USER_HOME%\wrapper\dists\apache-maven-3.9.9"
set "MVN_BIN=%DIST_DIR%\apache-maven-3.9.9\bin\mvn.cmd"

if not exist "%MVN_BIN%" (
    echo Downloading Apache Maven 3.9.9 for Maven Wrapper...
    powershell -NoProfile -ExecutionPolicy Bypass -Command ^
      "$ErrorActionPreference='Stop'; $url=(Get-Content '%PROPS_FILE%' | Where-Object { $_ -like 'distributionUrl=*' } | ForEach-Object { $_.Substring(16) }); New-Item -ItemType Directory -Force -Path '%DIST_DIR%' | Out-Null; $zip='%DIST_DIR%\apache-maven-3.9.9-bin.zip'; Invoke-WebRequest -Uri $url -OutFile $zip; Expand-Archive -Path $zip -DestinationPath '%DIST_DIR%' -Force; Remove-Item $zip -Force"
    if errorlevel 1 (
        echo Failed to download Apache Maven 3.9.9.
        exit /b 1
    )
)

call "%MVN_BIN%" %*
exit /b %ERRORLEVEL%
