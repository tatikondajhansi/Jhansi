-- Patient Service Database Schema
CREATE TABLE IF NOT EXISTS patients (
    id               UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id          UUID NOT NULL UNIQUE,
    date_of_birth    DATE,
    blood_group      VARCHAR(5),
    address          VARCHAR(500),
    emergency_contact VARCHAR(100),
    emergency_phone  VARCHAR(20),
    city             VARCHAR(100),
    state            VARCHAR(50),
    postal_code      VARCHAR(20),
    created_at       TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at       TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS medical_records (
    id            UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    patient_id    UUID NOT NULL REFERENCES patients(id) ON DELETE CASCADE,
    record_type   VARCHAR(30) NOT NULL,
    title         VARCHAR(200) NOT NULL,
    description   TEXT,
    recorded_date DATE,
    recorded_by   VARCHAR(100),
    created_at    TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at    TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_patients_user_id ON patients(user_id);
CREATE INDEX idx_patients_city ON patients(city);
CREATE INDEX idx_medical_records_patient_id ON medical_records(patient_id);

-- Sample patient linked to patient@healthcare.com (auth user a0000000-0000-4000-8000-000000000003)
INSERT INTO patients (id, user_id, date_of_birth, blood_group, address, emergency_contact, emergency_phone, city, state, postal_code)
VALUES (
    'a1000000-0000-4000-8000-000000000001',
    'a0000000-0000-4000-8000-000000000003',
    '1990-05-15',
    'O_POS',
    '123 Health Street, Apt 4B',
    'John Doe',
    '+10000000099',
    'New York',
    'NY',
    '10001'
) ON CONFLICT (user_id) DO NOTHING;

INSERT INTO medical_records (patient_id, record_type, title, description, recorded_date, recorded_by)
VALUES
(
    'a1000000-0000-4000-8000-000000000001',
    'ALLERGY',
    'Penicillin Allergy',
    'Severe allergic reaction - anaphylaxis risk',
    '2018-03-10',
    'Dr. Smith'
),
(
    'a1000000-0000-4000-8000-000000000001',
    'CHRONIC_CONDITION',
    'Type 2 Diabetes',
    'Managed with Metformin 500mg twice daily',
    '2020-01-20',
    'Dr. Smith'
);
