-- =====================================================================
-- Library Management System — Sample Seed Data
-- Run AFTER create_tables.sql
-- =====================================================================

USE library_db;

-- ---------------------------------------------------------------------
-- Librarians
-- Default admin login:      admin      / admin123
-- Default librarian login:  jlibrarian / librarian123
-- Passwords are stored as SHA-256 hashes (see PasswordUtils in the app).
-- ---------------------------------------------------------------------
INSERT INTO librarians (full_name, username, password, role, enabled) VALUES
('System Administrator', 'admin',      '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'ADMIN',     1),
('Jane Librarian',       'jlibrarian', 'ab8e89c55367f55a2f933b8dc8a9994d61f997df2b402274eb943fa22d77394a', 'LIBRARIAN', 1);

-- ---------------------------------------------------------------------
-- Categories
-- ---------------------------------------------------------------------
INSERT INTO categories (name, description) VALUES
('Fiction',            'Novels and short stories'),
('Non-Fiction',         'Factual and informational books'),
('Science & Technology', 'Computer science, engineering, and applied sciences'),
('History',             'Historical accounts and biographies'),
('Children',            'Books for young readers'),
('Self-Help',           'Personal development and motivation');

-- ---------------------------------------------------------------------
-- Books
-- ---------------------------------------------------------------------
INSERT INTO books (title, author, isbn, publisher, category_id, edition, rack_number, quantity, available_copies, status) VALUES
('The Great Gatsby',                 'F. Scott Fitzgerald', '9780743273565', 'Scribner',              1, '1st',  'A1', 5, 4, 'AVAILABLE'),
('To Kill a Mockingbird',            'Harper Lee',          '9780061120084', 'Harper Perennial',      1, '50th', 'A2', 4, 4, 'AVAILABLE'),
('1984',                             'George Orwell',       '9780451524935', 'Signet Classics',       1, 'Reissue', 'A3', 6, 5, 'AVAILABLE'),
('Sapiens: A Brief History of Humankind', 'Yuval Noah Harari','9780062316097', 'Harper',               2, '1st',  'B1', 3, 2, 'AVAILABLE'),
('Educated',                         'Tara Westover',       '9780399590504', 'Random House',          2, '1st',  'B2', 3, 3, 'AVAILABLE'),
('Clean Code',                       'Robert C. Martin',    '9780132350884', 'Prentice Hall',         3, '1st',  'C1', 4, 3, 'AVAILABLE'),
('Design Patterns',                  'Erich Gamma et al.',  '9780201633610', 'Addison-Wesley',        3, '1st',  'C2', 3, 3, 'AVAILABLE'),
('Introduction to Algorithms',       'Thomas H. Cormen',    '9780262033848', 'MIT Press',             3, '3rd',  'C3', 2, 2, 'AVAILABLE'),
('Guns, Germs, and Steel',           'Jared Diamond',       '9780393317558', 'W. W. Norton',          4, '1st',  'D1', 3, 3, 'AVAILABLE'),
('The Diary of a Young Girl',        'Anne Frank',          '9780553296983', 'Bantam',                4, 'Reissue', 'D2', 4, 4, 'AVAILABLE'),
('Charlotte''s Web',                 'E. B. White',         '9780064400558', 'HarperCollins',         5, '1st',  'E1', 5, 5, 'AVAILABLE'),
('Matilda',                          'Roald Dahl',          '9780142410370', 'Puffin Books',          5, '1st',  'E2', 4, 4, 'AVAILABLE'),
('Atomic Habits',                    'James Clear',         '9780735211292', 'Avery',                 6, '1st',  'F1', 6, 6, 'AVAILABLE'),
('The 7 Habits of Highly Effective People', 'Stephen R. Covey', '9781982137274', 'Simon & Schuster',   6, '30th', 'F2', 3, 3, 'AVAILABLE');

-- ---------------------------------------------------------------------
-- Members
-- ---------------------------------------------------------------------
INSERT INTO members (first_name, last_name, email, phone, address, registration_date, membership_status) VALUES
('Alice',   'Johnson',  'alice.johnson@example.com',  '9876543210', '221B Baker Street, Springfield',   '2025-01-15', 'ACTIVE'),
('Brian',   'Smith',    'brian.smith@example.com',    '9876543211', '12 Elm Street, Riverdale',          '2025-02-10', 'ACTIVE'),
('Carla',   'Davis',    'carla.davis@example.com',    '9876543212', '45 Maple Avenue, Gotham',           '2025-03-05', 'ACTIVE'),
('David',   'Wilson',   'david.wilson@example.com',   '9876543213', '78 Oak Lane, Metropolis',           '2025-03-22', 'INACTIVE'),
('Emma',    'Brown',    'emma.brown@example.com',     '9876543214', '9 Pine Road, Star City',            '2025-04-01', 'ACTIVE'),
('Farhan',  'Ali',      'farhan.ali@example.com',     '9876543215', '33 Cedar Street, Central City',     '2025-04-18', 'SUSPENDED'),
('Grace',   'Miller',   'grace.miller@example.com',   '9876543216', '5 Birch Boulevard, Coast City',     '2025-05-02', 'ACTIVE');

-- ---------------------------------------------------------------------
-- Book Issues (sample loan history — includes issued, returned, and overdue)
-- ---------------------------------------------------------------------
INSERT INTO book_issues (book_id, member_id, issue_date, due_date, return_date, renewed_count, fine_amount, status) VALUES
(1, 1, CURDATE() - INTERVAL 5 DAY,  CURDATE() + INTERVAL 9 DAY,  NULL, 0, 0.00, 'ISSUED'),
(3, 2, CURDATE() - INTERVAL 20 DAY, CURDATE() - INTERVAL 6 DAY,  NULL, 0, 30.00, 'OVERDUE'),
(4, 3, CURDATE() - INTERVAL 10 DAY, CURDATE() + INTERVAL 4 DAY,  NULL, 0, 0.00, 'ISSUED'),
(6, 5, CURDATE() - INTERVAL 3 DAY,  CURDATE() + INTERVAL 11 DAY, NULL, 0, 0.00, 'ISSUED'),
(8, 1, CURDATE() - INTERVAL 30 DAY, CURDATE() - INTERVAL 16 DAY, CURDATE() - INTERVAL 12 DAY, 0, 20.00, 'RETURNED'),
(13, 3, CURDATE() - INTERVAL 40 DAY, CURDATE() - INTERVAL 26 DAY, CURDATE() - INTERVAL 27 DAY, 0, 0.00, 'RETURNED');
