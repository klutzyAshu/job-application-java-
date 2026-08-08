-- jobportal.sql

CREATE DATABASE IF NOT EXISTS job_portal;
USE job_portal;

-- Users table (both employer and employee)
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('employer', 'employee') NOT NULL,
    full_name VARCHAR(100),
    email VARCHAR(100)
);

-- Jobs posted by employers
CREATE TABLE jobs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    employer_id INT NOT NULL,
    title VARCHAR(100) NOT NULL,
    qualifications TEXT,
    skills TEXT,
    company_info TEXT,
    date_posted DATE,
    last_date DATE,
    FOREIGN KEY (employer_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Applications submitted by employees
CREATE TABLE applications (
    id INT AUTO_INCREMENT PRIMARY KEY,
    job_id INT NOT NULL,
    employee_id INT NOT NULL,
    resume BLOB,
    cover_letter TEXT,
    date_applied DATE,
    FOREIGN KEY (job_id) REFERENCES jobs(id) ON DELETE CASCADE,
    FOREIGN KEY (employee_id) REFERENCES users(id) ON DELETE CASCADE
);
