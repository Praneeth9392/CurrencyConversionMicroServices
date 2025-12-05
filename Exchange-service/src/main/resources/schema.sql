Drop table if EXISTS currency_exchange;

CREATE TABLE IF NOT EXISTS currency_exchange (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    from_currency VARCHAR(10) NOT NULL,
    to_currency VARCHAR(10) NOT NULL,
    exchange_rate DOUBLE NOT NULL
);
