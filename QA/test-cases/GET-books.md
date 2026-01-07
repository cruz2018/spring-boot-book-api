# Test Cases: GET /api/books

## Purpose
Retrieve a list of all books in the system.

## Test Cases

### TC1: Get all books (success)
- **Precondition:** At least one book exists in the database
- **Request:**
  - Method: GET
  - URL: /api/books
- **Expected Result:**
  - Status: 200 OK
  - Response: JSON array of book objects

### TC2: Get all books (empty)
- **Precondition:** No books in the database
- **Request:**
  - Method: GET
  - URL: /api/books
- **Expected Result:**
  - Status: 200 OK
  - Response: Empty JSON array

## Negative Test Cases
- Not applicable (GET all should always return 200, even if empty)
