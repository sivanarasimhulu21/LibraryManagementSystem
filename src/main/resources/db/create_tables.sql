-- =====================================================================
-- Library Management System — Schema DDL
-- Database: library_db  |  Engine: InnoDB  |  Charset: utf8mb4
-- =====================================================================

CREATE DATABASE IF NOT EXISTS library_db
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE library_db;

SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS book_issues;
DROP TABLE IF EXISTS books;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS members;
DROP TABLE IF EXISTS librarians;

SET FOREIGN_KEY_CHECKS = 1;

-- ---------------------------------------------------------------------
-- categories
-- ---------------------------------------------------------------------
CREATE TABLE categories (
    id          INT UNSIGNED NOT NULL AUTO_INCREMENT,
    name        VARCHAR(80)  NOT NULL,
    description VARCHAR(255) NULL,
    PRIMARY KEY (id),
    CONSTRAINT uq_categories_name UNIQUE (name)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- ---------------------------------------------------------------------
-- books
-- ---------------------------------------------------------------------
CREATE TABLE books (
    id               INT UNSIGNED NOT NULL AUTO_INCREMENT,
    title            VARCHAR(150) NOT NULL,
    author           VARCHAR(100) NOT NULL,
    isbn             VARCHAR(20)  NOT NULL,
    publisher        VARCHAR(100) NULL,
    category_id      INT UNSIGNED NOT NULL,
    edition          VARCHAR(30)  NULL,
    rack_number      VARCHAR(20)  NULL,
    quantity         INT          NOT NULL DEFAULT 0,
    available_copies INT          NOT NULL DEFAULT 0,
    status           ENUM('AVAILABLE','UNAVAILABLE','DISCONTINUED') NOT NULL DEFAULT 'AVAILABLE',
    image_path       VARCHAR(255) NULL,
    PRIMARY KEY (id),
    CONSTRAINT uq_books_isbn UNIQUE (isbn),
    CONSTRAINT fk_books_category FOREIGN KEY (category_id) REFERENCES categories (id)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT chk_books_quantity CHECK (quantity >= 0),
    CONSTRAINT chk_books_available CHECK (available_copies >= 0 AND available_copies <= quantity),
    INDEX idx_books_title (title),
    INDEX idx_books_author (author),
    INDEX idx_books_category (category_id),
    INDEX idx_books_status (status)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- ---------------------------------------------------------------------
-- members
-- ---------------------------------------------------------------------
CREATE TABLE members (
    id                  INT UNSIGNED NOT NULL AUTO_INCREMENT,
    first_name          VARCHAR(40)  NOT NULL,
    last_name           VARCHAR(40)  NOT NULL,
    email               VARCHAR(80)  NOT NULL,
    phone               VARCHAR(20)  NOT NULL,
    address             VARCHAR(255) NOT NULL,
    registration_date   DATE         NOT NULL,
    membership_status   ENUM('ACTIVE','INACTIVE','SUSPENDED') NOT NULL DEFAULT 'ACTIVE',
    PRIMARY KEY (id),
    CONSTRAINT uq_members_email UNIQUE (email),
    INDEX idx_members_last_name (last_name),
    INDEX idx_members_status (membership_status)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- ---------------------------------------------------------------------
-- librarians (staff / admin accounts)
-- ---------------------------------------------------------------------
CREATE TABLE librarians (
    id        INT UNSIGNED NOT NULL AUTO_INCREMENT,
    full_name VARCHAR(80)  NOT NULL,
    username  VARCHAR(40)  NOT NULL,
    password  VARCHAR(255) NOT NULL COMMENT 'SHA-256 hash',
    role      ENUM('ADMIN','LIBRARIAN') NOT NULL DEFAULT 'LIBRARIAN',
    enabled   TINYINT(1)   NOT NULL DEFAULT 1,
    PRIMARY KEY (id),
    CONSTRAINT uq_librarians_username UNIQUE (username)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

-- ---------------------------------------------------------------------
-- book_issues (loan transactions)
-- ---------------------------------------------------------------------
CREATE TABLE book_issues (
    id            INT UNSIGNED NOT NULL AUTO_INCREMENT,
    book_id       INT UNSIGNED NOT NULL,
    member_id     INT UNSIGNED NOT NULL,
    issue_date    DATE NOT NULL,
    due_date      DATE NOT NULL,
    return_date   DATE NULL,
    renewed_count INT  NOT NULL DEFAULT 0,
    fine_amount   DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    status        ENUM('ISSUED','RETURNED','OVERDUE') NOT NULL DEFAULT 'ISSUED',
    PRIMARY KEY (id),
    CONSTRAINT fk_issues_book FOREIGN KEY (book_id) REFERENCES books (id)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_issues_member FOREIGN KEY (member_id) REFERENCES members (id)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT chk_issues_dates CHECK (due_date >= issue_date),
    INDEX idx_issues_book (book_id),
    INDEX idx_issues_member (member_id),
    INDEX idx_issues_status (status),
    INDEX idx_issues_due_date (due_date)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;
