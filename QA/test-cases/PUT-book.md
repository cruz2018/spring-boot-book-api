# Test Cases: PUT /api/books/{id}

## Purpose
Update an existing book by its ID.

## Test Cases

### TC1: Update book (success)
- **Precondition:** Book with ID exists
- **Request:**
  - Method: PUT
  - URL: /api/books/1
  - Body: {"title":"1984 (Updated)","author":"George Orwell","genre":"Dystopian Fiction"}
- **Expected Result:**
  - Status: 200 OK
  - Response: JSON object of updated book

### TC2: Update book (non-existent ID)
- **Precondition:** Book with ID does not exist
- **Request:**
  - Method: PUT
  - URL: /api/books/999
  - Body: {"title":"Test","author":"Test","genre":"Test"}
- **Expected Result:**
  - Status: 404 Not Found
  - Response: Error message (ResourceNotFoundException)

### TC3: Update book (invalid data)
- **Precondition:** Invalid data (e.g., empty title)
- **Request:**
  - Method: PUT
  - URL: /api/books/1
  - Body: {"title":"","author":"George Orwell","genre":"Dystopian Fiction"}
- **Expected Result:**
  - Status: 400 Bad Request
  - Response: Error message about invalid data
