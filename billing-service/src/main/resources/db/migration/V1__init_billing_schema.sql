CREATE TABLE payments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(), appointment_id UUID, patient_id UUID,
    amount DECIMAL(10,2) NOT NULL, currency VARCHAR(3) DEFAULT 'INR', status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    transaction_id VARCHAR(100), payment_gateway VARCHAR(20) DEFAULT 'RAZORPAY',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
