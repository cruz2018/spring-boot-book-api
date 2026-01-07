# Task 1.3: Add Validation

## 🎯 Goal
Implement proper data validation to prevent bad data from entering the system.

## 📚 What You'll Learn
- Bean Validation (JSR-303)
- @Valid annotation
- Custom validation messages
- Validation error handling

## 🔧 Implementation Steps

### Step 1: Add Validation Dependency
Already included in Spring Boot, but verify in `pom.xml`:
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

### Step 2: Add Validation Annotations to Book
Modify `Book.java`:
```java
import jakarta.validation.constraints.*;

public class Book {
    
    private Long id;
    
    @NotBlank(message = "Title is required")
    @Size(min = 1, max = 200, message = "Title must be between 1 and 200 characters")
    private String title;
    
    @NotBlank(message = "Author is required")
    @Size(min = 1, max = 100, message = "Author must be between 1 and 100 characters")
    private String author;
    
    @Size(max = 50, message = "Genre must be less than 50 characters")
    private String genre;
    
    // Constructors, getters, setters...
}
```

### Step 3: Use @Valid in Controller
Already done in `BookController.java`:
```java
@PostMapping
public Book createBook(@Valid @RequestBody Book book) {
    return bookService.createBook(book);
}

@PutMapping("/{id}")
public ResponseEntity<Book> updateBook(
    @PathVariable Long id, 
    @Valid @RequestBody Book book) {
    // ...
}
```

### Step 4: Add Global Exception Handler
Create `GlobalExceptionHandler.java`:
```java
package com.example.bookapi;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice  // Global exception handler
public class GlobalExceptionHandler {
    
    // Handle validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(
        MethodArgumentNotValidException ex) {
        
        Map<String, Object> response = new HashMap<>();
        Map<String, String> errors = new HashMap<>();
        
        // Extract field errors
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        
        response.put("timestamp", LocalDateTime.now());
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("errors", errors);
        
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
```

## ✅ Verification

### Test 1: Missing Title
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"author":"Test Author","genre":"Fiction"}'
```

**Expected Response (400)**:
```json
{
  "timestamp": "2025-12-24T...",
  "status": 400,
  "errors": {
    "title": "Title is required"
  }
}
```

### Test 2: Title Too Long
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"A'.repeat(201)'","author":"Author","genre":"Fiction"}'
```

**Expected Response (400)**:
```json
{
  "timestamp": "2025-12-24T...",
  "status": 400,
  "errors": {
    "title": "Title must be between 1 and 200 characters"
  }
}
```

## 🎓 Key Validation Annotations

| Annotation | Purpose | Example |
|-----------|---------|---------|
| @NotNull | Value cannot be null | `@NotNull Long id` |
| @NotBlank | String not null/empty/whitespace | `@NotBlank String title` |
| @Size | String/Collection size | `@Size(min=1, max=100)` |
| @Min / @Max | Numeric min/max | `@Min(0) int pages` |
| @Email | Valid email format | `@Email String email` |
| @Pattern | Regex pattern | `@Pattern(regexp="...")` |

## 📝 Error Response Format
```json
{
  "timestamp": "2025-12-24T10:30:00",
  "status": 400,
  "errors": {
    "title": "Title is required",
    "author": "Author must be between 1 and 100 characters"
  }
}
```

## 🧪 Integration Tests to Add
- testCreateBook_MissingTitle → 400
- testCreateBook_TitleTooLong → 400
- testCreateBook_MissingAuthor → 400
- testUpdateBook_InvalidData → 400

## ⏱️ Estimated Time
1-2 hours

## 📖 Resources
- [Bean Validation Guide](https://beanvalidation.org/)
- [Spring Validation](https://spring.io/guides/gs/validating-form-input/)
