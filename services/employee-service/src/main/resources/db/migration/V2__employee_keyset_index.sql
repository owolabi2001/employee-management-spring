-- Supports keyset pagination ORDER BY created_at DESC, id DESC
CREATE INDEX IF NOT EXISTS idx_employees_created_at_id_desc
    ON employee.employees (created_at DESC, id DESC);
