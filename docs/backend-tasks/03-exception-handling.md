# Task 2: Exception Handling

## 🎯 Goal
Implement professional exception handling with custom exceptions and global error responses.

## 📚 What You'll Learn
- Custom exception classes
- @ControllerAdvice pattern
- @ExceptionHandler methods
- Proper HTTP status codes
- Consistent error responses

## 🔧 Implementation Steps

### Step 1: Create Custom Exceptions

Create `BookNotFoundException.java`:
```java
package com.example.bookapi.exception;

public class BookNotFoundException extends RuntimeException {
    
    public BookNotFoundException(Long id) {
        super("Book not found with id: " + id);
    }
    
    public BookNotFoundException(String message) {
        super(message);
    }
}
```

Create `InvalidBookDataException.java`:
```java
package com.example.bookapi.exception;

public class InvalidBookDataException extends RuntimeException {
    
    public InvalidBookDataException(String message) {
        super(message);
    }
}
```

### Step 2: Update BookService to Throw Exceptions
Modify `BookService.java`:
```java
import com.example.bookapi.exception.BookNotFoundException;

@Service
public class BookService {
    
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id)
            .or(() -> {
                throw new BookNotFoundException(id);
            });
    }
    
    public Book updateBook(Long id, Book book) {
        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException(id);
        }
        book.setId(id);
        return bookRepository.save(book);
    }
    
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException(id);
        }
        bookRepository.deleteById(id);
    }
}
```

### Step 3: Create Error Response DTO
Create `ErrorResponse.java`:
```java
package com.example.bookapi.dto;

import java.time.LocalDateTime;

public class ErrorResponse {
    
    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
    
    public ErrorResponse(int status, String error, String message, String path) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
    }
    
    // Getters and setters...
}
```

### Step 4: Create Global Exception Handler
Create `GlobalExceptionHandler.java`:
```java
package com.example.bookapi.exception;

import com.example.bookapi.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice  // Handles exceptions globally
public class GlobalExceptionHandler {
    
    // Handle BookNotFoundException → 404
    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleBookNotFound(
        BookNotFoundException ex, 
        WebRequest request) {
        
        ErrorResponse error = new ErrorResponse(
            HttpStatus.NOT_FOUND.value(),
            "Not Found",
            ex.getMessage(),
            request.getDescription(false).replace("uri=", "")
        );
        
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
    
    // Handle InvalidBookDataException → 400
    @ExceptionHandler(InvalidBookDataException.class)
    public ResponseEntity<ErrorResponse> handleInvalidBookData(
        InvalidBookDataException ex, 
        WebRequest request) {
        
        ErrorResponse error = new ErrorResponse(
            HttpStatus.BAD_REQUEST.value(),
            "Bad Request",
            ex.getMessage(),
            request.getDescription(false).replace("uri=", "")
        );
        
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
    
    // Handle all other exceptions → 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGlobalException(
        Exception ex, 
        WebRequest request) {
        
        ErrorResponse error = new ErrorResponse(
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            "Internal Server Error",
            ex.getMessage(),
            request.getDescription(false).replace("uri=", "")
        );
        
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
```

### Step 5: Update BookController
Simplify controller - let exceptions bubble up:
```java
@GetMapping("/{id}")
public Book getBookById(@PathVariable Long id) {
    // If not found, service throws BookNotFoundException
    // Handler catches it and returns 404
    return bookService.getBookById(id);
}

@PutMapping("/{id}")
public Book updateBook(@PathVariable Long id, @Valid @RequestBody Book book) {
    // If not found, service throws BookNotFoundException
    return bookService.updateBook(id, book);
}

@DeleteMapping("/{id}")
@ResponseStatus(HttpStatus.NO_CONTENT)
public void deleteBook(@PathVariable Long id) {
    // If not found, service throws BookNotFoundException
    bookService.deleteBook(id);
}
```

## ✅ Verification

### Test 1: Book Not Found (404)
```bash
curl -X GET http://localhost:8080/api/books/999
```

**Expected Response**:
```json
{
  "timestamp": "2025-12-24T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Book not found with id: 999",
  "path": "/api/books/999"
}
```

### Test 2: Update Non-Existent Book (404)
```bash
curl -X PUT http://localhost:8080/api/books/999 \
  -H "Content-Type: application/json" \
  -d '{"title":"Test","author":"Author","genre":"Fiction"}'
```

**Expected Response**: Same 404 format

## 🎓 HTTP Status Codes

| Code | Meaning | When to Use |
|------|---------|-------------|
| 200 | OK | Successful GET, PUT |
| 201 | Created | Successful POST |
| 204 | No Content | Successful DELETE |
| 400 | Bad Request | Invalid data, validation errors |
| 404 | Not Found | Resource doesn't exist |
| 500 | Internal Server Error | Unexpected server error |

## 📝 Error Response Structure
```json
{
  "timestamp": "ISO-8601 datetime",
  "status": 404,
  "error": "Not Found",
  "message": "Detailed error message",
  "path": "/api/books/123"
}
```

## 🧪 Tests to Update
- Integration tests should expect error responses
- Add tests for error scenarios
- Verify status codes and error messages

## ⏱️ Estimated Time
2-3 hours

## 📖 Resources
- [Spring Exception Handling](https://spring.io/blog/2013/11/01/exception-handling-in-spring-mvc)
- [HTTP Status Codes](https://httpstatuses.com/)
