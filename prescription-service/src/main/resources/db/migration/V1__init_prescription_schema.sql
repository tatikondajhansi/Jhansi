CREATE TABLE prescriptions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(), appointment_id UUID, doctor_id UUID, patient_id UUID,
    diagnosis VARCHAR(500), medications JSONB, file_url VARCHAR(500), ai_summary TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX idx_prescriptions_patient ON prescriptions(patient_id);
