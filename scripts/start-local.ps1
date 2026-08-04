# Start Healthcare Platform locally (requires Postgres, Redis, Kafka running)

Write-Host "=== Healthcare Platform - Local Startup ===" -ForegroundColor Cyan
Write-Host "Ensure PostgreSQL (5432), Redis (6379), Kafka (9092) are running." -ForegroundColor Yellow
Write-Host ""

$services = @(
    @{ Name = "Eureka";       Module = "eureka-server";       Port = 8761 },
    @{ Name = "Config";       Module = "config-server";       Port = 8888 },
    @{ Name = "Auth";         Module = "auth-service";         Port = 8081 },
    @{ Name = "Patient";      Module = "patient-service";      Port = 8082 },
    @{ Name = "Doctor";       Module = "doctor-service";       Port = 8083 },
    @{ Name = "Appointment";  Module = "appointment-service";  Port = 8084 },
    @{ Name = "Billing";      Module = "billing-service";     Port = 8085 },
    @{ Name = "Notification"; Module = "notification-service"; Port = 8086 },
    @{ Name = "Prescription"; Module = "prescription-service"; Port = 8087 },
    @{ Name = "Review";       Module = "review-service";       Port = 8088 },
    @{ Name = "Search";       Module = "search-service";       Port = 8089 },
    @{ Name = "Gateway";      Module = "api-gateway";          Port = 8080 }
)

foreach ($svc in $services) {
    Write-Host "Starting $($svc.Name) on port $($svc.Port)..." -ForegroundColor Green
    Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd c:\project; mvn spring-boot:run -pl $($svc.Module)" -WindowStyle Minimized
    Start-Sleep -Seconds 8
}

Write-Host ""
Write-Host "All services starting. Gateway: http://localhost:8080" -ForegroundColor Cyan
Write-Host "Eureka: http://localhost:8761 | Login: patient@healthcare.com / Password@123" -ForegroundColor Cyan
