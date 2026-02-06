CREATE TABLE IF NOT EXISTS clients (
                                       id BIGSERIAL PRIMARY KEY,
                                       full_name VARCHAR(120) NOT NULL,
    phone VARCHAR(40) NOT NULL UNIQUE
    );

CREATE TABLE IF NOT EXISTS vehicles (
                                        id BIGSERIAL PRIMARY KEY,
                                        type VARCHAR(20) NOT NULL,
    model VARCHAR(120) NOT NULL,
    daily_price NUMERIC(10,2) NOT NULL CHECK (daily_price >= 0),
    available BOOLEAN NOT NULL DEFAULT TRUE
    );

CREATE TABLE IF NOT EXISTS rentals (
                                       id BIGSERIAL PRIMARY KEY,
                                       client_id BIGINT NOT NULL REFERENCES clients(id) ON DELETE RESTRICT,
    vehicle_id BIGINT NOT NULL REFERENCES vehicles(id) ON DELETE RESTRICT,
    days INT NOT NULL CHECK (days > 0),
    total_price NUMERIC(12,2) NOT NULL CHECK (total_price >= 0),
    status VARCHAR(20) NOT NULL
    );
