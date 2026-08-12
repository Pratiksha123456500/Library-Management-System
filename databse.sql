

Library-Management-System/
├── Java files...
├── README.md
└── database.sql



  
-- ============================================
-- Library Management System Database
-- ============================================

CREATE DATABASE IF NOT EXISTS library_db;

USE library_db;


-- ============================================
-- 1. ADMIN TABLE
-- ============================================

CREATE TABLE IF NOT EXISTS admin (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE,
    password VARCHAR(50)
);


-- ============================================
-- 2. BOOK TABLE
-- ============================================

CREATE TABLE IF NOT EXISTS book (
    book_id INT AUTO_INCREMENT PRIMARY KEY,
    book_name VARCHAR(100) NOT NULL,
    author VARCHAR(100) NOT NULL,
    category VARCHAR(50),
    quantity INT NOT NULL
);


-- ============================================
-- 3. ISSUE BOOK TABLE
-- ============================================

CREATE TABLE IF NOT EXISTS issue_book (
    issue_id INT AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    book_id INT NOT NULL,
    issue_date DATE NOT NULL,
    return_date DATE NULL
);


-- ============================================
-- ADMIN TEST DATA
-- ============================================

INSERT INTO admin (username, password)
VALUES ('Pratiksha', '1234');


-- ============================================
-- BOOK TEST DATA
-- ============================================

INSERT INTO book (book_name, author, category, quantity)
VALUES
('Core Java', 'Rashmi Kanta Das', 'Java', 5),
('Java: The Complete Reference', 'Herbert Schildt', 'Java', 3),
('Clean Code', 'Robert C. Martin', 'Programming', 4),
('Head First Java', 'Kathy Sierra', 'Java', 2);


-- ============================================
-- CHECK DATA
-- ============================================

SELECT * FROM admin;

SELECT * FROM book;

SELECT * FROM issue_book;
