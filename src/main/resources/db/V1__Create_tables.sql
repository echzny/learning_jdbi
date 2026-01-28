CREATE TABLE IF NOT EXISTS users (
  id           TEXT    PRIMARY KEY,
  uuid         TEXT,
  name         TEXT    NOT NULL,
  type         TEXT    NOT NULL,
  mail_to      TEXT,
  enabled      INTEGER NOT NULL,
  created_at   INTEGER NOT NULL
);
