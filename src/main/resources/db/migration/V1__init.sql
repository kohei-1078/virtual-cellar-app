CREATE TABLE IF NOT EXISTS wine (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    country VARCHAR(50) NOT NULL,
    type VARCHAR(20),
    vintage INT,
    price NUMERIC(10,2),
    notes VARCHAR(1000),
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);
