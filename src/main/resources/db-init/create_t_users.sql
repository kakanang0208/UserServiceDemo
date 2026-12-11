CREATE TABLE IF NOT EXISTS t_users
(
    id         VARCHAR(36) PRIMARY KEY,
    email      VARCHAR(60) NOT NULL UNIQUE,
    password   VARCHAR(60) NOT NULL,
    first_name VARCHAR(60),
    last_name  VARCHAR(60),
    token_expires_at TIMESTAMP
);
