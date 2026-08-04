CREATE TABLE reviews (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(), doctor_id UUID NOT NULL, patient_id UUID NOT NULL,
    appointment_id UUID NOT NULL UNIQUE, rating INT NOT NULL CHECK (rating BETWEEN 1 AND 5),
    comment VARCHAR(1000), created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX idx_reviews_doctor ON reviews(doctor_id);
