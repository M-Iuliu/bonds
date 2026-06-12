CREATE TABLE bonds (
    bond_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    bond_name VARCHAR(255),
    bond_type VARCHAR(255) NOT NULL,
    issuer VARCHAR(255) NOT NULL,
    credit_rating VARCHAR(255) NOT NULL,
    currency VARCHAR(255) NOT NULL,
    coupon DECIMAL(15, 2) NOT NULL,
    face_value DECIMAL(15, 2),
    coupon_day DATE NOT NULL,
    issue_date DATE NOT NULL,
    maturity_date DATE NOT NULL,
    created_at TIMESTAMP,
    created_by VARCHAR(255),
    updated_at TIMESTAMP,
    updated_by VARCHAR(255),
    deleted_at TIMESTAMP,
    deleted_by VARCHAR(255),
    active BOOLEAN DEFAULT TRUE
);

CREATE TABLE bonds_prices (
    price_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    bond_id BIGINT,
    price DECIMAL(15, 2) NOT NULL,
    bond_yield DECIMAL(10, 5) NOT NULL,
    created_at TIMESTAMP,
    created_by VARCHAR(255),
    updated_at TIMESTAMP,
    updated_by VARCHAR(255),
    deleted_at TIMESTAMP,
    deleted_by VARCHAR(255),
    active BOOLEAN DEFAULT TRUE,
    CONSTRAINT fk_bond
        FOREIGN KEY (bond_id)
        REFERENCES bonds(bond_id)
        ON DELETE CASCADE
);
