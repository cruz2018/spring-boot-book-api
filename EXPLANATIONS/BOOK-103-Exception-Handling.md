# Exception Handling (BOOK-103)

## What You Did
You refactored your Spring Boot backend to use professional exception handling for all book-related operations. This means:
- **No more Optional<Book> in your service/controller API**: Instead of returning `Optional<Book>`, your service methods now return `Book` directly and throw a custom exception if not found.
- **Custom Exception**: You created a `ResourceNotFoundException` to represent missing resources (like a book that doesn't exist).
- **Global Exception Handler**: You implemented a `@ControllerAdvice` class (e.g., `GlobalExceptionHandler`) to catch exceptions and return a standardized error response to the client.
- **Error DTO**: You created an `ErrorResponse` class to send consistent error messages (with fields like `timestamp`, `status`, `error`, `message`, `path`).
- **Controller Refactor**: Your controller methods now assume success and let exceptions bubble up, making the code cleaner and easier to read.

## Why This Is Professional
- **Separation of Concerns**: Business logic (service) is separate from error handling (exception handler).
- **Consistent API**: All errors are returned in a standard format, making it easier for frontend and API consumers to handle errors.
- **Cleaner Code**: No more manual `if (notFound)` checks or `Optional` unwrapping in controllers.
- **Automatic HTTP Status Codes**: The exception handler can set the correct HTTP status (e.g., 404 for not found, 400 for validation errors).
- **Easier Maintenance**: Adding new error types or changing error formats is centralized in one place.

## How It Works (Technical Flow)
1. **Service Layer**: Throws `ResourceNotFoundException` if a book is not found.
2. **Controller Layer**: Calls service methods directly. If an exception is thrown, it is not caught here.
3. **Global Exception Handler**: Catches exceptions like `ResourceNotFoundException` and validation errors, returning a structured `ErrorResponse` with the right HTTP status.
4. **Client**: Receives a clear, consistent error message (JSON) for any error.

## Example
**Before:**
```java
public ResponseEntity<Book> getBook(Long id) {
    Optional<Book> book = bookService.getBookById(id);
    if (book.isPresent()) {
        return ResponseEntity.ok(book.get());
    } else {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }
}
```

**After:**
```java
public Book getBook(Long id) {
    return bookService.getBookById(id); // throws if not found
}
```

**Global Exception Handler:**
```java
@ExceptionHandler(ResourceNotFoundException.class)
public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex, HttpServletRequest req) {
    ErrorResponse error = new ErrorResponse(...);
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
}
```

## Summary
This approach is the industry standard for modern Spring Boot APIs. It makes your codebase:
- More robust
- Easier to test
- Simpler to maintain
- Friendlier for API consumers

**You now have a clean, professional error handling architecture!**
