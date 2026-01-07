# SQL Commands Reference - H2 Database

This guide contains all useful SQL commands you can run in the H2 Console (`http://localhost:8080/h2-console`).

---

## 🔍 View Your Data

### Basic Queries
```sql
-- See all books
SELECT * FROM BOOKS;

-- Count how many books you have
SELECT COUNT(*) FROM BOOKS;

-- Get a specific book by ID
SELECT * FROM BOOKS WHERE ID = 1;

-- Search books by title
SELECT * FROM BOOKS WHERE TITLE LIKE '%Java%';

-- Search books by author
SELECT * FROM BOOKS WHERE AUTHOR = 'Robert Martin';

-- Order books by title
SELECT * FROM BOOKS ORDER BY TITLE;

-- Get only first 3 books
SELECT * FROM BOOKS LIMIT 3;

-- See newest books first
SELECT * FROM BOOKS ORDER BY ID DESC;
```

---

## ➕ Insert New Books

### Single Book
```sql
INSERT INTO BOOKS (TITLE, AUTHOR, ISBN, PUBLISHED_YEAR) 
VALUES ('Clean Code', 'Robert Martin', '978-0132350884', 2008);
```

### Multiple Books
```sql
INSERT INTO BOOKS (TITLE, AUTHOR, ISBN, PUBLISHED_YEAR) VALUES
('The Pragmatic Programmer', 'Andrew Hunt', '978-0201616224', 1999),
('Design Patterns', 'Gang of Four', '978-0201633610', 1994),
('Refactoring', 'Martin Fowler', '978-0201485677', 1999);
```

### Without Optional Fields
```sql
INSERT INTO BOOKS (TITLE, AUTHOR) 
VALUES ('Effective Java', 'Joshua Bloch');
```

---

## ✏️ Update Books

### Update Single Field
```sql
-- Update a book's title
UPDATE BOOKS SET TITLE = 'Clean Code - Updated' WHERE ID = 1;

-- Update author
UPDATE BOOKS SET AUTHOR = 'New Author Name' WHERE ID = 2;

-- Update ISBN
UPDATE BOOKS SET ISBN = '978-1234567890' WHERE ID = 3;
```

### Update Multiple Fields
```sql
UPDATE BOOKS 
SET TITLE = 'New Title', AUTHOR = 'New Author', PUBLISHED_YEAR = 2024
WHERE ID = 2;
```

### Conditional Updates
```sql
-- Update all books published in 2008
UPDATE BOOKS SET PUBLISHED_YEAR = 2009 WHERE PUBLISHED_YEAR = 2008;

-- Update books by specific author
UPDATE BOOKS SET AUTHOR = 'Robert C. Martin' WHERE AUTHOR = 'Robert Martin';
```

---

## 🗑️ Delete Books

### Delete by ID
```sql
DELETE FROM BOOKS WHERE ID = 1;
```

### Delete by Criteria
```sql
-- Delete books by author
DELETE FROM BOOKS WHERE AUTHOR = 'Unknown';

-- Delete books without ISBN
DELETE FROM BOOKS WHERE ISBN IS NULL;

-- Delete old books
DELETE FROM BOOKS WHERE PUBLISHED_YEAR < 1990;
```

### Delete All (Careful!)
```sql
-- This deletes EVERYTHING
DELETE FROM BOOKS;
```

---

## 🔧 Advanced Queries

### Filtering
```sql
-- Books published after 2000
SELECT * FROM BOOKS WHERE PUBLISHED_YEAR > 2000;

-- Books published between years
SELECT * FROM BOOKS WHERE PUBLISHED_YEAR BETWEEN 2000 AND 2010;

-- Books with ISBN
SELECT * FROM BOOKS WHERE ISBN IS NOT NULL;

-- Books without ISBN
SELECT * FROM BOOKS WHERE ISBN IS NULL;

-- Find books with long titles
SELECT TITLE, LENGTH(TITLE) AS TITLE_LENGTH 
FROM BOOKS 
WHERE LENGTH(TITLE) > 50;
```

### Aggregations
```sql
-- Count books per author
SELECT AUTHOR, COUNT(*) AS BOOK_COUNT 
FROM BOOKS 
GROUP BY AUTHOR;

-- Books published per year
SELECT PUBLISHED_YEAR, COUNT(*) AS TOTAL 
FROM BOOKS 
GROUP BY PUBLISHED_YEAR 
ORDER BY PUBLISHED_YEAR;

-- Average publication year
SELECT AVG(PUBLISHED_YEAR) AS AVG_YEAR FROM BOOKS;

-- Oldest and newest books
SELECT MIN(PUBLISHED_YEAR) AS OLDEST, MAX(PUBLISHED_YEAR) AS NEWEST FROM BOOKS;
```

### Duplicate Detection
```sql
-- Find duplicate ISBNs
SELECT ISBN, COUNT(*) 
FROM BOOKS 
GROUP BY ISBN 
HAVING COUNT(*) > 1;

-- Find duplicate titles
SELECT TITLE, COUNT(*) 
FROM BOOKS 
GROUP BY TITLE 
HAVING COUNT(*) > 1;
```

### Pattern Matching
```sql
-- Case-insensitive search
SELECT * FROM BOOKS WHERE UPPER(TITLE) LIKE UPPER('%java%');

-- Books starting with specific letter
SELECT * FROM BOOKS WHERE TITLE LIKE 'C%';

-- Books ending with specific word
SELECT * FROM BOOKS WHERE TITLE LIKE '%Code';

-- Books containing specific word
SELECT * FROM BOOKS WHERE TITLE LIKE '%Design%';
```

---

## 📋 Table Information

### Schema Information
```sql
-- See table structure (columns, types)
SHOW COLUMNS FROM BOOKS;

-- Get detailed table information
SELECT * FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_NAME = 'BOOKS';

-- Get column information
SELECT * FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_NAME = 'BOOKS';

-- See all tables in database
SHOW TABLES;
```

### Database Statistics
```sql
-- Total number of tables
SELECT COUNT(*) FROM INFORMATION_SCHEMA.TABLES;

-- Database size (H2 specific)
SELECT * FROM INFORMATION_SCHEMA.SETTINGS WHERE NAME = 'info.FILE_SIZE';
```

---

## 🏗️ Database Management

### Table Modifications
```sql
-- Add a new column
ALTER TABLE BOOKS ADD COLUMN PRICE DECIMAL(10,2);

-- Add column with default value
ALTER TABLE BOOKS ADD COLUMN RATING INTEGER DEFAULT 0;

-- Drop a column
ALTER TABLE BOOKS DROP COLUMN PRICE;

-- Rename column (H2 syntax)
ALTER TABLE BOOKS ALTER COLUMN AUTHOR RENAME TO BOOK_AUTHOR;

-- Rename table
ALTER TABLE BOOKS RENAME TO LIBRARY_BOOKS;
```

### Reset Auto-Increment
```sql
-- Reset ID counter (careful - may cause conflicts!)
ALTER TABLE BOOKS ALTER COLUMN ID RESTART WITH 1;

-- Reset to specific number
ALTER TABLE BOOKS ALTER COLUMN ID RESTART WITH 100;
```

### Drop and Recreate
```sql
-- Drop table (deletes everything!)
DROP TABLE IF EXISTS BOOKS;

-- Recreate table
CREATE TABLE BOOKS (
    ID BIGINT AUTO_INCREMENT PRIMARY KEY,
    TITLE VARCHAR(255) NOT NULL,
    AUTHOR VARCHAR(255) NOT NULL,
    ISBN VARCHAR(13),
    PUBLISHED_YEAR INTEGER
);
```

---

## 💡 H2-Specific Commands

### System Functions
```sql
-- Show H2 version
SELECT H2VERSION();

-- Current timestamp
SELECT CURRENT_TIMESTAMP();

-- Current date
SELECT CURRENT_DATE();

-- Current time
SELECT CURRENT_TIME();
```

### Database Information
```sql
-- Show all settings
SELECT * FROM INFORMATION_SCHEMA.SETTINGS;

-- Show current locks
SELECT * FROM INFORMATION_SCHEMA.LOCKS;

-- Show sessions
SELECT * FROM INFORMATION_SCHEMA.SESSIONS;

-- Show users
SELECT * FROM INFORMATION_SCHEMA.USERS;
```

### Performance
```sql
-- Analyze table statistics
ANALYZE TABLE BOOKS;

-- Show query plan
EXPLAIN SELECT * FROM BOOKS WHERE ID = 1;
```

---

## 🎯 Quick Test Commands

### Common Testing Queries
```sql
-- Quick overview
SELECT ID, TITLE, AUTHOR FROM BOOKS;

-- Verify your 5 books are there
SELECT COUNT(*) AS TOTAL_BOOKS FROM BOOKS;

-- Check for null values
SELECT * FROM BOOKS WHERE TITLE IS NULL OR AUTHOR IS NULL;

-- Check data types
SELECT 
    ID, 
    TYPEOF(ID) AS ID_TYPE,
    TYPEOF(TITLE) AS TITLE_TYPE,
    TYPEOF(PUBLISHED_YEAR) AS YEAR_TYPE
FROM BOOKS
LIMIT 1;
```

### Sample Test Data
```sql
-- Insert test books
INSERT INTO BOOKS (TITLE, AUTHOR, ISBN, PUBLISHED_YEAR) VALUES
('Test Book 1', 'Test Author 1', '978-0000000001', 2020),
('Test Book 2', 'Test Author 2', '978-0000000002', 2021),
('Test Book 3', 'Test Author 3', '978-0000000003', 2022);

-- Clean up test data
DELETE FROM BOOKS WHERE TITLE LIKE 'Test Book%';
```

---

## 🚫 Common Mistakes to Avoid

### Don't Do This
```sql
-- ❌ Missing WHERE clause (deletes everything!)
DELETE FROM BOOKS;

-- ❌ Wrong quotes (use single quotes for strings)
SELECT * FROM BOOKS WHERE TITLE = "Clean Code";  -- Wrong
SELECT * FROM BOOKS WHERE TITLE = 'Clean Code';  -- Correct

-- ❌ Case sensitivity in H2 (table names are uppercase)
SELECT * FROM books;   -- Might work but not recommended
SELECT * FROM BOOKS;   -- Correct

-- ❌ Forgetting to commit (H2 auto-commits by default)
```

### Do This Instead
```sql
-- ✅ Always use WHERE for DELETE/UPDATE
DELETE FROM BOOKS WHERE ID = 1;

-- ✅ Use single quotes for strings
SELECT * FROM BOOKS WHERE AUTHOR = 'Robert Martin';

-- ✅ Use uppercase for table names
SELECT * FROM BOOKS;

-- ✅ Test with SELECT before DELETE/UPDATE
SELECT * FROM BOOKS WHERE ID = 1;  -- Verify first
DELETE FROM BOOKS WHERE ID = 1;    -- Then delete
```

---

## 📊 Useful Reporting Queries

```sql
-- Books by author with count
SELECT 
    AUTHOR, 
    COUNT(*) AS TOTAL_BOOKS,
    MIN(PUBLISHED_YEAR) AS FIRST_BOOK,
    MAX(PUBLISHED_YEAR) AS LATEST_BOOK
FROM BOOKS
GROUP BY AUTHOR
ORDER BY TOTAL_BOOKS DESC;

-- Books per decade
SELECT 
    FLOOR(PUBLISHED_YEAR / 10) * 10 AS DECADE,
    COUNT(*) AS BOOKS_IN_DECADE
FROM BOOKS
WHERE PUBLISHED_YEAR IS NOT NULL
GROUP BY FLOOR(PUBLISHED_YEAR / 10)
ORDER BY DECADE;

-- Books with complete information
SELECT * FROM BOOKS 
WHERE TITLE IS NOT NULL 
  AND AUTHOR IS NOT NULL 
  AND ISBN IS NOT NULL 
  AND PUBLISHED_YEAR IS NOT NULL;
```

---

## 🔗 Quick Reference

### Most Used Commands
| Command | Purpose | Example |
|---------|---------|---------|
| `SELECT * FROM BOOKS;` | View all books | See all data |
| `SELECT * FROM BOOKS WHERE ID = 1;` | Find by ID | Get specific book |
| `INSERT INTO BOOKS (TITLE, AUTHOR) VALUES ('...', '...');` | Add book | Insert new record |
| `UPDATE BOOKS SET TITLE = '...' WHERE ID = 1;` | Update book | Modify existing |
| `DELETE FROM BOOKS WHERE ID = 1;` | Delete book | Remove record |
| `SELECT COUNT(*) FROM BOOKS;` | Count books | Get total |

### H2 Console Connection
- **URL**: `jdbc:h2:file:./data/bookdb`
- **Driver**: `org.h2.Driver`
- **Username**: `sa`
- **Password**: *(empty)*

---

## 📚 Additional Resources

- [H2 Database SQL Grammar](http://www.h2database.com/html/grammar.html)
- [H2 Functions Reference](http://www.h2database.com/html/functions.html)
- [SQL Tutorial](https://www.w3schools.com/sql/)

---

**Last Updated**: December 26, 2025  
**Database**: H2 2.2.224  
**Project**: Book API
