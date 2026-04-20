CREATE SCHEMA IF NOT EXISTS employee;

CREATE TABLE employee.employees (
    id UUID PRIMARY KEY,
    email VARCHAR(320) NOT NULL UNIQUE,
    full_name VARCHAR(255) NOT NULL,
    department VARCHAR(120),
    salary_amount NUMERIC(19, 4) NOT NULL,
    salary_currency VARCHAR(3) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_employee_email ON employee.employees (email);
CREATE INDEX idx_employee_department ON employee.employees (department);
