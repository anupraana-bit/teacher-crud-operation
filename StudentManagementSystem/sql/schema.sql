-- =====================================================
-- Student Management System - Database Script
-- =====================================================

DROP DATABASE IF EXISTS studentdb;
CREATE DATABASE studentdb;
USE studentdb;

CREATE TABLE students (
    student_id   INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    email        VARCHAR(100) NOT NULL,
    course       VARCHAR(50)  NOT NULL,
    marks        DOUBLE       NOT NULL
);

-- Optional sample data (uncomment to use)
-- INSERT INTO students (student_id, student_name, email, course, marks)
-- VALUES
-- (101, 'Aarav Sharma', 'aarav@example.com', 'Computer Science', 88.5),
-- (102, 'Priya Singh',  'priya@example.com', 'Information Tech', 92.0),
-- (103, 'Rohan Gupta',  'rohan@example.com', 'Electronics',      75.25);
