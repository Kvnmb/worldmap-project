@echo off
call ./mvnw.cmd clean package -DskipTests
if %ERRORLEVEL% neq 0 (
    echo Maven build failed
    exit /b %ERRORLEVEL%
)

docker compose down --rmi all
if %ERRORLEVEL% neq 0 (
    echo Docker down failed
    exit /b %ERRORLEVEL%
)

docker compose up -d
