CREATE DATABASE IF NOT EXISTS cms;
USE cms;

CREATE TABLE IF NOT EXISTS Student (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS Faculty (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS Marks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    subject VARCHAR(100) NOT NULL,
    score INT NOT NULL,
    CONSTRAINT chk_score CHECK (score BETWEEN 0 AND 100),
    CONSTRAINT uq_student_subject UNIQUE (student_id, subject),
    CONSTRAINT fk_marks_student FOREIGN KEY (student_id)
        REFERENCES Student(id) ON DELETE CASCADE
);
