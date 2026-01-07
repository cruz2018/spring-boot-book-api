# Test Cases: DELETE /api/books/{id}

## Purpose
Delete a book by its ID.

## Test Cases

### TC1: Delete book (success)
- **Precondition:** Book with ID exists
- **Request:**
  - Method: DELETE
  - URL: /api/books/1
- **Expected Result:**
  - Status: 204 No Content
  - Response: (empty)

### TC2: Delete book (non-existent ID)
- **Precondition:** Book with ID does not exist
- **Request:**
  - Method: DELETE
  - URL: /api/books/999
- **Expected Result:**
  - Status: 404 Not Found
  - Response: Error message (ResourceNotFoundException)

### TC3: Delete book (invalid ID)
- **Precondition:** Invalid ID format
- **Request:**
  - Method: DELETE
  - URL: /api/books/abc
- **Expected Result:**
  - Status: 400 Bad Request
  - Response: Error message about invalid ID
