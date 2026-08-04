CREATE TABLE doctors (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(), user_id UUID NOT NULL UNIQUE,
    specialization VARCHAR(100) NOT NULL, license_number VARCHAR(50) NOT NULL UNIQUE,
    consultation_fee DECIMAL(10,2) NOT NULL, rating DOUBLE PRECISION DEFAULT 0,
    bio TEXT, city VARCHAR(100), state VARCHAR(50), latitude DOUBLE PRECISION, longitude DOUBLE PRECISION,
    active BOOLEAN DEFAULT TRUE, created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE TABLE doctor_availability (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(), doctor_id UUID NOT NULL REFERENCES doctors(id) ON DELETE CASCADE,
    day_of_week VARCHAR(10), start_time TIME, end_time TIME,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
INSERT INTO doctors (id,user_id,specialization,license_number,consultation_fee,rating,bio,city,state,latitude,longitude) VALUES
('b1000000-0000-4000-8000-000000000001','a0000000-0000-4000-8000-000000000002','Cardiology','MD-12345',150.00,4.8,'Senior cardiologist','New York','NY',40.7128,-74.0060)
ON CONFLICT (user_id) DO NOTHING;
INSERT INTO doctor_availability (doctor_id,day_of_week,start_time,end_time) VALUES
('b1000000-0000-4000-8000-000000000001','MONDAY','09:00','17:00'),
('b1000000-0000-4000-8000-000000000001','WEDNESDAY','09:00','17:00');
