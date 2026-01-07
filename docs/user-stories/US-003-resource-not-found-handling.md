# US-003: Resource Not Found Handling

## User Story
**As an** API consumer  
**I want** clear error messages when I request a book that doesn't exist  
**So that** I know the book ID is invalid and can handle it appropriately in my application

## Acceptance Criteria
- [ ] GET /api/books/{id} with non-existent ID returns HTTP 404
- [ ] PUT /api/books/{id} with non-existent ID returns HTTP 404
- [ ] DELETE /api/books/{id} with non-existent ID returns HTTP 404
- [ ] Error message includes the specific book ID that was not found
- [ ] Response format is consistent with validation errors

## Technical Tasks
- **BOOK-103**: Exception Handling
  - Create custom ResourceNotFoundException class
  - Update BookService to throw exceptions when book not found
  - Enhance GlobalExceptionHandler to handle ResourceNotFoundException
  - Return HTTP 404 with formatted error message

## Business Value
**Priority**: Medium  
**Story Points**: 3

Improves API clarity and helps consumers handle errors gracefully.

## Status

---

## Technical Explanation: Unit Testing Strategy for Exception Handling

**Goal:**
Ensure that all exception handling logic (custom exceptions and global handler) is robust, predictable, and covered by automated unit tests.

**Approach:**
- Write unit tests for custom exception classes (e.g., ResourceNotFoundException) to verify message formatting and constructors.
- Write unit tests for the global exception handler (@ControllerAdvice) to ensure it returns the correct HTTP status and error response structure when exceptions are thrown.
- Use JUnit 5 for test structure and assertions.
- Use MockMvc for controller-level tests, or direct method calls for handler methods.
- Mock dependencies to isolate the unit under test.

**Best Practices:**
- Use descriptive test names (e.g., shouldReturn404WhenResourceNotFound).
- Test both positive and negative scenarios.
- Validate all fields in the error response (status, error, message, path).
- Keep tests focused and independent.

**Example Test Files:**
- ResourceNotFoundExceptionTest.java
- GlobalExceptionHandlerTest.java
- ErrorResponseTest.java

**Why:**
This ensures that error handling is reliable, user-friendly, and safe to refactor, and that API consumers always receive clear, consistent error messages.

## Expected Behavior
```json
// Request: GET /api/books/999
// Response: HTTP 404
{
  "timestamp": "2025-12-25T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Book not found with id: 999"
}
```

## Related Files (to be modified)
- `src/main/java/com/example/bookapi/exception/ResourceNotFoundException.java` (NEW)
- `src/main/java/com/example/bookapi/BookService.java` (Update)
- `src/main/java/com/example/bookapi/GlobalExceptionHandler.java` (Update)
