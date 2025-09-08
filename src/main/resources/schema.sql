CREATE TABLE IF NOT EXISTS wallets (
    id UUID PRIMARY KEY,
    owner VARCHAR(50) NOT NULL,
    balance NUMERIC(19,2) NOT NULL,
    currencycode VARCHAR(3) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP
);


CREATE TABLE IF NOT EXISTS ledger_entries (
  id UUID PRIMARY KEY,
  wallet_id UUID NOT NULL REFERENCES wallets(id),
  amount NUMERIC(19,2) NOT NULL,
  currency CHAR(3) NOT NULL,
  type VARCHAR(20) NOT NULL,
  occurred_at TIMESTAMP NOT NULL,
  correlation_id VARCHAR(255),
  description VARCHAR(20)
);