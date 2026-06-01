CREATE TABLE verifications (
   verification_id VARCHAR(100) PRIMARY KEY,
   query_text VARCHAR(255) NOT NULL,
   source ENUM('FREE', 'PREMIUM') NOT NULL,
   total_results INT NOT NULL,
   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);