# BOOK-103: Implement Global Exception Handling

## 📋 Task Information

**Type**: Story  
**Priority**: Medium  
**Epic**: Error Handling  
**Sprint**: Sprint 2  
**Story Points**: 3  
**Assignee**: Backend Developer  
**Reporter**: Tech Lead  

---

## 📝 Description

Implement professional exception handling with custom exceptions and global error responses. All exceptions should be handled consistently with proper HTTP status codes and error messages.

**Current State**: Exceptions bubble up, inconsistent error responses  
**Desired State**: All exceptions handled globally with consistent format

---

## 🎯 Acceptance Criteria

- [ ] BookNotFoundException created (404)
- [ ] InvalidBookDataException created (400)
- [ ] GlobalExceptionHandler with @ControllerAdvice
- [ ] All exceptions return consistent error format
- [ ] Proper HTTP status codes (404, 400, 500)
- [ ] Error responses include timestamp, status, message, path
- [ ] BookService throws exceptions instead of returning Optional.empty()
- [ ] All exception tests pass
- [ ] Documentation updated

---

## 🔧 Technical Details

### Custom Exceptions

**BookNotFoundException**
- Thrown when book ID not found
- HTTP Status: 404 Not Found
- Use case: GET, PUT, DELETE non-existent book

**InvalidBookDataException**
- Thrown when business logic validation fails
- HTTP Status: 400 Bad Request
- Use case: Invalid data beyond basic validation

### Files to Create
1. **exception/BookNotFoundException.java**
2. **exception/InvalidBookDataException.java**
3. **dto/ErrorResponse.java**

### Files to Modify
1. **GlobalExceptionHandler.java** - Add exception handlers
2. **BookService.java** - Throw exceptions instead of returning empty
3. **BookController.java** - Simplify (let exceptions bubble)

---

## 📚 Implementation Steps

### Step 1: Create Exception Classes (20 min)

**Create exception/BookNotFoundException.java**
```java
public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(Long id) {
        super("Book not found with id: " + id);
    }
}
```

**Create exception/InvalidBookDataException.java**
```java
public class InvalidBookDataException extends RuntimeException {
    public InvalidBookDataException(String message) {
        super(message);
    }
}
```

### Step 2: Create Error Response DTO (10 min)

**Create dto/ErrorResponse.java**
```java
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
    
    // Constructor, getters, setters
}
```

### Step 3: Update GlobalExceptionHandler (30 min)

Add handlers for:
- BookNotFoundException → 404
- InvalidBookDataException → 400
- Exception (catch-all) → 500
- MethodArgumentNotValidException → 400 (already exists)

### Step 4: Refactor BookService (25 min)

Change methods to throw exceptions:
- getBookById: throw BookNotFoundException if not found
- updateBook: throw BookNotFoundException if not found
- deleteBook: throw BookNotFoundException if not found

### Step 5: Simplify BookController (15 min)

Remove Optional handling:
- getBookById returns Book (not ResponseEntity<Book>)
- updateBook returns Book (not ResponseEntity<Book>)
- deleteBook returns void with @ResponseStatus(NO_CONTENT)

### Step 6: Write Tests (30 min)

Integration tests:
- testGetBookById_NotFound_Returns404
- testUpdateBook_NotFound_Returns404
- testDeleteBook_NotFound_Returns404
- Verify error response format

### Step 7: Manual Testing (10 min)

Test with curl:
- GET /api/books/999 → 404
- PUT /api/books/999 → 404
- DELETE /api/books/999 → 404

---

## ✅ Definition of Done

- [ ] Custom exceptions created
- [ ] ErrorResponse DTO created
- [ ] GlobalExceptionHandler updated
- [ ] BookService refactored
- [ ] BookController simplified
- [ ] All tests passing
- [ ] Manual testing completed
- [ ] Code reviewed
- [ ] Documentation updated

---

## 🧪 Testing Strategy

### Test Cases

**Test 1: Get Non-Existent Book (404)**
```bash
GET /api/books/999
Expected Response:
{
  "timestamp": "2025-12-24T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Book not found with id: 999",
  "path": "/api/books/999"
}
```

**Test 2: Update Non-Existent Book (404)**
```bash
PUT /api/books/999
Body: {"title":"Test","author":"Author","genre":"Fiction"}
Expected: Same 404 format
```

**Test 3: Delete Non-Existent Book (404)**
```bash
DELETE /api/books/999
Expected: Same 404 format
```

**Test 4: Server Error (500)**
```bash
Simulate unexpected error
Expected:
{
  "timestamp": "2025-12-24T10:30:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "Unexpected error occurred",
  "path": "/api/books/..."
}
```

---

## 📊 HTTP Status Codes

| Code | Meaning | When to Use | Exception |
|------|---------|-------------|-----------|
| 200 | OK | Successful GET, PUT | - |
| 201 | Created | Successful POST | - |
| 204 | No Content | Successful DELETE | - |
| 400 | Bad Request | Invalid data | InvalidBookDataException |
| 404 | Not Found | Resource doesn't exist | BookNotFoundException |
| 500 | Server Error | Unexpected error | Exception |

---

## 📊 Error Response Structure

```json
{
  "timestamp": "ISO-8601 datetime",
  "status": 404,
  "error": "Not Found",
  "message": "Detailed error message",
  "path": "/api/books/123"
}
```

---

## 📊 Effort Breakdown

| Activity | Estimated Time |
|----------|----------------|
| Create exceptions | 20 min |
| Create ErrorResponse | 10 min |
| Update handler | 30 min |
| Refactor service | 25 min |
| Simplify controller | 15 min |
| Write tests | 30 min |
| Manual testing | 10 min |
| **Total** | **140 min (~2.5 hours)** |

---

## 🔗 Related Tasks

- **Blocked By**: BOOK-102 (Validation)
- **Blocks**: None
- **Related**: BOOK-101 (Database Integration)

---

## 📖 Learning Resources

- [Spring Exception Handling](https://spring.io/blog/2013/11/01/exception-handling-in-spring-mvc)
- [@ControllerAdvice Guide](https://spring.io/guides/tutorials/rest/)
- [HTTP Status Codes](https://httpstatuses.com/)
- [REST Error Handling Best Practices](https://www.baeldung.com/exception-handling-for-rest-with-spring)

---

## 💡 Notes

- RuntimeException = unchecked (don't need throws declaration)
- @ControllerAdvice handles exceptions globally
- Can have multiple exception handlers
- Order matters - specific exceptions before generic
- Always include helpful error messages

---

**Created**: December 24, 2025  
**Last Updated**: December 24, 2025  
**Status**: To Do
