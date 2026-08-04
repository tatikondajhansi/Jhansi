# REST API Specification

Base URL (via Gateway): `http://localhost:8080`

All responses use the standard envelope:

```json
{
  "success": true,
  "message": "Optional message",
  "data": { },
  "correlationId": "uuid",
  "timestamp": "2026-08-04T12:00:00Z"
}
```

---

## Auth Service — `/api/v1/auth`

### POST /register

Register a new user.

**Request:**
```json
{
  "email": "user@example.com",
  "password": "Password@123",
  "firstName": "John",
  "lastName": "Doe",
  "phone": "+1234567890",
  "role": "PATIENT"
}
```

**Response (201):**
```json
{
  "success": true,
  "data": {
    "accessToken": "eyJ...",
    "refreshToken": "uuid-token",
    "tokenType": "Bearer",
    "expiresIn": 900,
    "userId": "uuid",
    "email": "user@example.com",
    "role": "PATIENT"
  }
}
```

### POST /login

**Request:**
```json
{
  "email": "patient@healthcare.com",
  "password": "Password@123"
}
```

### POST /refresh

**Request:**
```json
{
  "refreshToken": "uuid-token"
}
```

### POST /logout

**Request:**
```json
{
  "refreshToken": "uuid-token"
}
```

---

## Patient Service — `/api/v1/patients`

| Method | Endpoint | Role | Description |
|--------|----------|------|-------------|
| POST | `/api/v1/patients` | ADMIN | Create patient profile |
| GET | `/api/v1/patients/{id}` | PATIENT (own), DOCTOR, ADMIN | Get patient by ID |
| GET | `/api/v1/patients/user/{userId}` | PATIENT (own), DOCTOR, ADMIN | Get by auth user ID |
| GET | `/api/v1/patients` | DOCTOR, ADMIN | List all patients (paginated) |
| PUT | `/api/v1/patients/{id}` | PATIENT (own), ADMIN | Update profile |
| DELETE | `/api/v1/patients/{id}` | ADMIN | Delete profile |
| POST | `/api/v1/patients/{id}/medical-records` | DOCTOR, PATIENT (own), ADMIN | Add medical record |
| GET | `/api/v1/patients/{id}/medical-records` | DOCTOR, PATIENT (own), ADMIN | Get medical history |

### Sample: Get patient medical history

```bash
curl http://localhost:8080/api/v1/patients/a1000000-0000-4000-8000-000000000001/medical-records \
  -H "Authorization: Bearer <access_token>"
```

---

## Doctor Service — `/api/v1/doctors` (Phase 2)

| Method | Endpoint | Role | Description |
|--------|----------|------|-------------|
| GET | `/api/v1/doctors` | ALL | List doctors |
| GET | `/api/v1/doctors/{id}` | ALL | Get doctor details |
| POST | `/api/v1/doctors` | ADMIN | Create doctor profile |
| PUT | `/api/v1/doctors/{id}/availability` | DOCTOR | Set availability |

---

## Appointment Service — `/api/v1/appointments` (Phase 2)

| Method | Endpoint | Role | Description |
|--------|----------|------|-------------|
| POST | `/api/v1/appointments` | PATIENT | Book appointment |
| GET | `/api/v1/appointments/{id}` | ALL | Get appointment |
| PUT | `/api/v1/appointments/{id}/cancel` | PATIENT, DOCTOR | Cancel appointment |
| GET | `/api/v1/appointments/patient/{patientId}` | PATIENT | List patient appointments |

---

## Billing Service — `/api/v1/billing` (Phase 2)

| Method | Endpoint | Role | Description |
|--------|----------|------|-------------|
| POST | `/api/v1/billing/payments` | PATIENT | Initiate payment |
| GET | `/api/v1/billing/payments/{id}` | PATIENT, ADMIN | Get payment status |
| POST | `/api/v1/billing/webhook/razorpay` | PUBLIC | Payment webhook |

---

## Error Responses

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/v1/auth/register",
  "correlationId": "uuid",
  "fieldErrors": [
    { "field": "email", "message": "must be a well-formed email address" }
  ]
}
```

## Authentication

Protected endpoints require:
```
Authorization: Bearer <access_token>
```

Optional tracing header:
```
X-Correlation-Id: <uuid>
```
