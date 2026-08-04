CREATE TABLE appointments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(), patient_id UUID NOT NULL, doctor_id UUID NOT NULL,
    appointment_datetime TIMESTAMPTZ NOT NULL, status VARCHAR(20) NOT NULL DEFAULT 'SCHEDULED',
    reason VARCHAR(500), notes TEXT, cancellation_reason VARCHAR(500),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX idx_appointments_patient ON appointments(patient_id);
CREATE INDEX idx_appointments_doctor ON appointments(doctor_id);
