-- Script to create an admin user in the database
-- Run this in your MySQL database after the application has created the tables

-- Example: Create admin user with username "admin" and password "admin123"
-- The password hash below is BCrypt encoded "admin123"
INSERT INTO users (username, email, password_hash, role, created_at) 
VALUES (
    'admin', 
    'admin@perfume.com', 
    '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG',  -- password: admin123
    'ADMIN',
    NOW()
);

-- Verify the admin user was created
SELECT id, username, email, role, created_at FROM users WHERE username = 'admin';

-- Optional: Update an existing user to admin role
-- UPDATE users SET role = 'ADMIN' WHERE username = 'your_username';

-- Note: If you want a different password, you can:
-- 1. Register through the web interface first (will create as CUSTOMER)
-- 2. Then run: UPDATE users SET role = 'ADMIN' WHERE username = 'your_username';
