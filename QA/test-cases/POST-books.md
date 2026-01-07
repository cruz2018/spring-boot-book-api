# Test Cases: POST /api/books

## Purpose
Create a new book in the system.

## Test Cases

### TC1: Create book (success)
- **Precondition:** Valid book data
- **Request:**
  - Method: POST
  - URL: /api/books
  - Body: {"title":"1984","author":"George Orwell","genre":"Dystopian Fiction"}
- **Expected Result:**
  - Status: 201 Created
  - Response: JSON object of created book (with ID)

### TC2: Create book (missing field)
- **Precondition:** Missing required field (e.g., title)
- **Request:**
  - Method: POST
  - URL: /api/books
  - Body: {"author":"George Orwell","genre":"Dystopian Fiction"}
- **Expected Result:**
  - Status: 400 Bad Request
  - Response: Error message about missing field

### TC3: Create book (invalid data)
- **Precondition:** Invalid data (e.g., empty title)
- **Request:**
  - Method: POST
  - URL: /api/books
  - Body: {"title":"","author":"George Orwell","genre":"Dystopian Fiction"}
- **Expected Result:**
  - Status: 400 Bad Request
  - Response: Error message about invalid data
