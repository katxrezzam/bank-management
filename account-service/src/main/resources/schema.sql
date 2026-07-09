CREATE TABLE IF NOT EXISTS account (
    id UUID PRIMARY KEY,
    account_number VARCHAR(20) NOT NULL UNIQUE,
    customer_id UUID NOT NULL,
    type VARCHAR(20) NOT NULL,
    balance NUMERIC(19, 2) NOT NULL,
    currency VARCHAR(10) NOT NULL,
    status VARCHAR(20) NOT NULL
);
