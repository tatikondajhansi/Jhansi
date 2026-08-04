# Architecture & Domain Model

## Entity Relationship Diagram

```mermaid
erDiagram
    USERS ||--o{ REFRESH_TOKENS : has
    USERS ||--o| PATIENTS : "is (role=PATIENT)"
    USERS ||--o| DOCTORS : "is (role=DOCTOR)"
    
    PATIENTS ||--o{ APPOINTMENTS : books
    DOCTORS ||--o{ APPOINTMENTS : attends
    APPOINTMENTS ||--o| PAYMENTS : generates
    APPOINTMENTS ||--o{ PRESCRIPTIONS : results_in
    APPOINTMENTS ||--o{ REVIEWS : receives
    
    DOCTORS ||--o{ DOCTOR_SPECIALIZATIONS : has
    DOCTORS ||--o{ DOCTOR_AVAILABILITY : defines
    DOCTORS ||--o{ REVIEWS : receives

    USERS {
        uuid id PK
        string email UK
        string password
        string first_name
        string last_name
        enum role "ADMIN|DOCTOR|PATIENT"
        boolean enabled
        timestamp created_at
    }

    PATIENTS {
        uuid id PK
        uuid user_id FK
        date date_of_birth
        string blood_group
        string address
        string emergency_contact
    }

    DOCTORS {
        uuid id PK
        uuid user_id FK
        string specialization
        string license_number UK
        decimal consultation_fee
        double rating
        string bio
        json location
    }

    APPOINTMENTS {
        uuid id PK
        uuid patient_id FK
        uuid doctor_id FK
        datetime appointment_datetime
        enum status "SCHEDULED|CONFIRMED|COMPLETED|CANCELLED"
        string reason
        string notes
    }

    PAYMENTS {
        uuid id PK
        uuid appointment_id FK
        decimal amount
        string currency
        enum status "PENDING|SUCCESS|FAILED|REFUNDED"
        string transaction_id
        string payment_gateway
    }

    PRESCRIPTIONS {
        uuid id PK
        uuid appointment_id FK
        uuid doctor_id FK
        uuid patient_id FK
        string diagnosis
        json medications
        string file_url
        string ai_summary
    }

    REVIEWS {
        uuid id PK
        uuid doctor_id FK
        uuid patient_id FK
        uuid appointment_id FK
        int rating
        string comment
    }
```

## Kafka Event Flow

```mermaid
flowchart LR
    AS[Appointment Service] -->|appointment-created| K[Kafka]
    AS -->|appointment-cancelled| K
    BS[Billing Service] -->|payment-success| K
    BS -->|payment-failed| K
    PS[Prescription Service] -->|prescription-created| K
    K --> NS[Notification Service]
    K --> SS[Search Service]
```

## Service Boundaries

Each microservice owns its database (Database-per-Service pattern):

| Service | Database | Cache DB |
|---------|----------|----------|
| auth-service | healthcare_auth | Redis DB 0 |
| patient-service | healthcare_patient | Redis DB 1 |
| doctor-service | healthcare_doctor | Redis DB 2 |
| appointment-service | healthcare_appointment | Redis DB 3 |
| billing-service | healthcare_billing | - |
| prescription-service | healthcare_prescription | - |
| review-service | healthcare_review | - |
| search-service | - | Redis DB 4 |

## Security Model

- **JWT Access Tokens**: 15-minute expiry, validated at API Gateway
- **Refresh Tokens**: 7-day expiry, stored in PostgreSQL + Redis
- **RBAC Roles**: ADMIN, DOCTOR, PATIENT
- **Gateway Headers**: X-User-Id, X-User-Role, X-Correlation-Id propagated to services
