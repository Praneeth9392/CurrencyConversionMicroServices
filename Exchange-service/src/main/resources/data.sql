TRUNCATE TABLE currency_exchange;

INSERT INTO currency_exchange (from_currency, to_currency, exchange_rate) VALUES
('USD', 'INR', 83.50),
('EUR', 'INR', 90.25),
('GBP', 'INR', 102.75),
('INR', 'USD', 0.012),
('INR', 'EUR', 0.011),
('JPY', 'INR', 0.62);
