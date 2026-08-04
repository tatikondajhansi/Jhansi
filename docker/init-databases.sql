-- Initialize databases for all microservices
CREATE DATABASE healthcare_auth;
CREATE DATABASE healthcare_patient;
CREATE DATABASE healthcare_doctor;
CREATE DATABASE healthcare_appointment;
CREATE DATABASE healthcare_billing;
CREATE DATABASE healthcare_prescription;
CREATE DATABASE healthcare_review;

GRANT ALL PRIVILEGES ON DATABASE healthcare_auth TO healthcare;
GRANT ALL PRIVILEGES ON DATABASE healthcare_patient TO healthcare;
GRANT ALL PRIVILEGES ON DATABASE healthcare_doctor TO healthcare;
GRANT ALL PRIVILEGES ON DATABASE healthcare_appointment TO healthcare;
GRANT ALL PRIVILEGES ON DATABASE healthcare_billing TO healthcare;
GRANT ALL PRIVILEGES ON DATABASE healthcare_prescription TO healthcare;
GRANT ALL PRIVILEGES ON DATABASE healthcare_review TO healthcare;
