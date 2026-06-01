CREATE TABLE companies (
   id BIGINT AUTO_INCREMENT PRIMARY KEY,
   cin VARCHAR(20) NOT NULL,
   company_name VARCHAR(255) NOT NULL,
   registration_date DATE NOT NULL,
   address VARCHAR(500) NOT NULL,
   active BOOLEAN NOT NULL,
   source ENUM('FREE', 'PREMIUM') NOT NULL,
   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_companies_cin
    ON companies(cin, source);

CREATE INDEX idx_companies_active
    ON companies(active, source);