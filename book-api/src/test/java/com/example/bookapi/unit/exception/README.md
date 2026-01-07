# Exception Handling Unit Tests

This folder contains unit tests for exception handling features in the Book API.

## What to Test Here
- Custom exception classes (e.g., ResourceNotFoundException)
- Global exception handler (@ControllerAdvice)
- Error response structure (ErrorResponse DTO)

## Example Test Files
- ResourceNotFoundExceptionTest.java
- GlobalExceptionHandlerTest.java
- ErrorResponseTest.java

Organize all exception-related unit tests in this folder for clarity and maintainability.

---

## Unit Testing Strategy & Best Practices

**Purpose:**
Unit tests verify that each class and method works as expected in isolation. For exception handling, this means:
- Ensuring custom exceptions produce the correct messages.
- Verifying the global exception handler returns the correct HTTP status and error response structure.

**Best Practices:**
- Use descriptive test method names (e.g., `shouldReturn404WhenResourceNotFound`).
- Test both positive and negative scenarios.
- Use JUnit 5 for modern, readable tests.
- Use assertions to check exception messages and response contents.
- Mock dependencies to isolate the unit under test.

**Typical Steps:**
1. Create test classes that mirror your main code structure.
2. For custom exceptions, test all constructors and message formats.
3. For the global exception handler, use MockMvc (for controllers) or direct method calls (for handler methods) to simulate exceptions and verify responses.
4. Run tests frequently to catch regressions early.

**Example:**
See `ResourceNotFoundExceptionTest.java` for how to test exception constructors and messages.

**Why This Matters:**
Well-structured unit tests make your codebase more reliable, easier to maintain, and safer to refactor. They also serve as living documentation for how your error handling is expected to work.