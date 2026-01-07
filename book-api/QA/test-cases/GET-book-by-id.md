# Test Cases: GET /api/books/{id}

## Purpose
Retrieve a single book by its ID.

## Test Cases

### TC1: Get book by valid ID (success)
- **Precondition:** Book with ID exists
- **Request:**
  - Method: GET
  - URL: /api/books/1
- **Expected Result:**
  - Status: 200 OK
  - Response: JSON object of the book

### TC2: Get book by non-existent ID
- **Precondition:** Book with ID does not exist
- **Request:**
  - Method: GET
  - URL: /api/books/999
- **Expected Result:**
  - Status: 404 Not Found
  - Response: Error message (ResourceNotFoundException)

### TC3: Get book by invalid ID (non-numeric)
- **Precondition:** Invalid ID format
- **Request:**
  - Method: GET
  - URL: /api/books/abc
- **Expected Result:**
  - Status: 400 Bad Request
  - Response: Error message about invalid ID
