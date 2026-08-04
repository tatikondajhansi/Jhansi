@echo off
echo Building Healthcare Platform...
call mvn clean package -DskipTests -q
if errorlevel 1 (
    echo BUILD FAILED
    exit /b 1
)
echo.
echo BUILD SUCCESS - All 12 microservices compiled.
echo.
echo JAR files:
dir /b *\target\*-SNAPSHOT.jar 2>nul
echo.
echo Next steps:
echo   1. Start Postgres, Redis, Kafka
echo   2. Run: scripts\start-local.ps1
echo   3. Or:  docker-compose up --build
