<<<<<<< HEAD
# Healthcare Appointment Management Platform

Java 21 | Spring Boot 3.3 | Spring Cloud | PostgreSQL | Redis | Kafka

## All 12 Microservices — Complete ✅

| # | Service | Port | Status |
|---|---------|------|--------|
| 1 | Config Server | 8888 | ✅ Built & tested |
| 2 | Eureka Server | 8761 | ✅ Built & tested |
| 3 | API Gateway | 8080 | ✅ Built & tested |
| 4 | Auth Service | 8081 | ✅ Built & tested |
| 5 | Patient Service | 8082 | ✅ Built & tested |
| 6 | Doctor Service | 8083 | ✅ Built |
| 7 | Appointment Service | 8084 | ✅ Built |
| 8 | Billing Service | 8085 | ✅ Built |
| 9 | Notification Service | 8086 | ✅ Built |
| 10 | Prescription Service | 8087 | ✅ Built |
| 11 | Review Service | 8088 | ✅ Built |
| 12 | Search Service | 8089 | ✅ Built |

**Build:** `mvn clean package` — BUILD SUCCESS (Java 21)  
**Tests:** `mvn test` — 11 tests passing

## Prerequisites

- **Java 21** (required — Spring Boot 3 won't compile on Java 8)
- Maven 3.9+
- Docker (optional, for full stack)

## Build

```powershell
cd c:\project
mvn clean package          # BUILD SUCCESS
mvn test                   # 11 tests passing
scripts\build.bat          # quick build script
```

## Run (local)

Requires PostgreSQL (5432), Redis (6379), Kafka (9092).

```powershell
# Start all 12 services
.\scripts\start-local.ps1

# Or minimum stack manually
mvn spring-boot:run -pl eureka-server
mvn spring-boot:run -pl auth-service
mvn spring-boot:run -pl api-gateway
```

## Full Docker Stack (install Docker Desktop first)

```powershell
docker-compose up --build
```

## Test Login

```powershell
curl -X POST http://localhost:8080/api/v1/auth/login `
  -H "Content-Type: application/json" `
  -d '{"email":"patient@healthcare.com","password":"Password@123"}'
```

| Email | Password | Role |
|-------|----------|------|
| admin@healthcare.com | Password@123 | ADMIN |
| dr.smith@healthcare.com | Password@123 | DOCTOR |
| patient@healthcare.com | Password@123 | PATIENT |

## Key Endpoints (via Gateway :8080)

- `POST /api/v1/auth/login` — Login
- `GET /api/v1/patients/{id}` — Patient profile
- `GET /api/v1/doctors` — List doctors
- `POST /api/v1/appointments` — Book appointment
- `POST /api/v1/billing/payments` — Initiate payment
- `GET /api/v1/search/doctors?specialization=Cardiology` — Search
- `POST /api/v1/reviews` — Rate a doctor

## Docs

- [Architecture & ER Diagram](docs/ARCHITECTURE.md)
- [API Specification](docs/API-SPECIFICATION.md)
- [Postman Collection](docs/postman/Healthcare-Platform.postman_collection.json)
- Eureka Dashboard: http://localhost:8761
- Swagger (Auth): http://localhost:8081/swagger-ui.html
=======
# Jhansi
>>>>>>> 62158ccd56ba8a72946b0a734627b182ff59d597
