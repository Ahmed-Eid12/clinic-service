USE clinic;

-------------------------------------------------
-- ROLES
-------------------------------------------------
CREATE TABLE roles
(
    id BIGINT IDENTITY(1,1) PRIMARY KEY,

    name NVARCHAR(50) NOT NULL UNIQUE,
    description NVARCHAR(200),

    deleted BIT NOT NULL DEFAULT 0,

    created_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    updated_at DATETIME2,

    created_by NVARCHAR(100),
    updated_by NVARCHAR(100)
);

-------------------------------------------------
-- USERS
-------------------------------------------------
CREATE TABLE users
(
    id BIGINT IDENTITY(1,1) PRIMARY KEY,

    username NVARCHAR(100) NOT NULL UNIQUE,
    password NVARCHAR(255) NOT NULL,

    full_name NVARCHAR(200) NOT NULL,

    email NVARCHAR(200),

    role_id BIGINT NOT NULL,

    enabled BIT NOT NULL DEFAULT 1,

    deleted BIT NOT NULL DEFAULT 0,

    created_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    updated_at DATETIME2,

    created_by NVARCHAR(100),
    updated_by NVARCHAR(100),

    CONSTRAINT fk_users_role
        FOREIGN KEY (role_id)
        REFERENCES roles(id)
);

-------------------------------------------------
-- PATIENTS
-------------------------------------------------
CREATE TABLE patients
(
    id BIGINT IDENTITY(1,1) PRIMARY KEY,

    first_name NVARCHAR(100) NOT NULL,

    last_name NVARCHAR(100) NOT NULL,

    gender CHAR(1),

    birth_date DATE,

    phone NVARCHAR(30),

    email NVARCHAR(200),

    address NVARCHAR(500),

    insurance_company NVARCHAR(200),

    insurance_number NVARCHAR(100),

    medical_history NVARCHAR(MAX),

    deleted BIT NOT NULL DEFAULT 0,

    created_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    updated_at DATETIME2,

    created_by NVARCHAR(100),
    updated_by NVARCHAR(100)
);

-------------------------------------------------
-- APPOINTMENTS
-------------------------------------------------
CREATE TABLE appointments
(
    id BIGINT IDENTITY(1,1) PRIMARY KEY,

    patient_id BIGINT NOT NULL,

    doctor_id BIGINT NOT NULL,

    appointment_date DATE NOT NULL,

    start_time TIME NOT NULL,

    end_time TIME NOT NULL,

    status NVARCHAR(30) NOT NULL,

    notes NVARCHAR(MAX),

    deleted BIT NOT NULL DEFAULT 0,

    created_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    updated_at DATETIME2,

    created_by NVARCHAR(100),
    updated_by NVARCHAR(100),

    CONSTRAINT fk_appointment_patient
        FOREIGN KEY (patient_id)
        REFERENCES patients(id),

    CONSTRAINT fk_appointment_doctor
        FOREIGN KEY (doctor_id)
        REFERENCES users(id)
);

-------------------------------------------------
-- INVOICES
-------------------------------------------------
CREATE TABLE invoices
(
    id BIGINT IDENTITY(1,1) PRIMARY KEY,

    patient_id BIGINT NOT NULL,

    appointment_id BIGINT,

    invoice_number NVARCHAR(50) UNIQUE,

    invoice_date DATE,

    sub_total DECIMAL(18,2),

    vat DECIMAL(18,2),

    discount DECIMAL(18,2),
	
	vat_amount DECIMAL(18,2),

    discount_amount DECIMAL(18,2),

    total DECIMAL(18,2),

    payment_status NVARCHAR(30),

    deleted BIT NOT NULL DEFAULT 0,

    created_at DATETIME2 NOT NULL DEFAULT GETDATE(),
    updated_at DATETIME2,

    created_by NVARCHAR(100),
    updated_by NVARCHAR(100),

    CONSTRAINT fk_invoice_patient
        FOREIGN KEY(patient_id)
        REFERENCES patients(id),

    CONSTRAINT fk_invoice_appointment
        FOREIGN KEY(appointment_id)
        REFERENCES appointments(id)
);

-------------------------------------------------
-- INVOICE ITEMS
-------------------------------------------------
CREATE TABLE invoice_items
(
    id BIGINT IDENTITY(1,1) PRIMARY KEY,

    invoice_id BIGINT NOT NULL,

    description NVARCHAR(500),

    quantity INT NOT NULL,

    unit_price DECIMAL(18,2) NOT NULL,

    total DECIMAL(18,2) NOT NULL,

    CONSTRAINT fk_invoice_item_invoice
        FOREIGN KEY(invoice_id)
        REFERENCES invoices(id)
);

-------------------------------------------------
-- PAYMENTS
-------------------------------------------------
CREATE TABLE payments
(
    id BIGINT IDENTITY(1,1) PRIMARY KEY,

    invoice_id BIGINT NOT NULL,

    amount DECIMAL(18,2) NOT NULL,

    payment_method NVARCHAR(100),
	
	reference_number NVARCHAR(100),

    payment_date DATETIME2 NOT NULL DEFAULT GETDATE(),

    notes NVARCHAR(500),

    CONSTRAINT fk_payment_invoice
        FOREIGN KEY(invoice_id)
        REFERENCES invoices(id)
);

-------------------------------------------------
-- AUDIT LOGS
-------------------------------------------------
CREATE TABLE audit_logs
(
    id BIGINT IDENTITY(1,1) PRIMARY KEY,

    username NVARCHAR(100),

    action_name NVARCHAR(200),

    table_name NVARCHAR(200),

    record_id BIGINT,

    description NVARCHAR(MAX),

    created_at DATETIME2 NOT NULL DEFAULT GETDATE()
);

-------------------------------------------------
-- INDEXES
-------------------------------------------------
CREATE INDEX ix_patient_phone
ON patients(phone);

CREATE INDEX ix_patient_name
ON patients(first_name, last_name);

CREATE INDEX ix_appointment_date
ON appointments(appointment_date);

CREATE INDEX ix_appointment_patient
ON appointments(patient_id);

CREATE INDEX ix_appointment_doctor
ON appointments(doctor_id);

CREATE INDEX ix_invoice_patient
ON invoices(patient_id);

-------------------------------------------------
-- DEFAULT ROLES
-------------------------------------------------
INSERT INTO roles (name, description)
VALUES
('ADMIN', 'System Administrator'),
('DOCTOR', 'Doctor'),
('RECEPTIONIST', 'Receptionist');

-------------------------------------------------
-- DEFAULT ADMIN USER
-------------------------------------------------
INSERT INTO users
(
    username,
    password,
    full_name,
    email,
    role_id
)
VALUES
(
    'admin',
    '$2a$10$nX/yvPW3UxFZvgrpsN4uC.ai40kL5U80Syn6lJ2TJE.DUX0Q.AWSK',
    'System Administrator',
    'admin@clinic.com',
    1
);