CREATE SCHEMA IF NOT EXISTS currency;

-- Placeholder for optional audit / snapshots (chapter 10 can extend)
CREATE TABLE currency.provider_health (
    id BIGSERIAL PRIMARY KEY,
    checked_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    provider VARCHAR(64) NOT NULL,
    ok BOOLEAN NOT NULL
);
