# BookService Unit Testing Strategy

## Purpose
Ensure all business logic in BookService is reliable, maintainable, and covered by automated tests.

## What to Test
- **CRUD Operations:**
  - Create (addBook)
  - Read (getBookById, getAllBooks)
  - Update (updateBook)
  - Delete (deleteBook)
- **Error Scenarios:**
  - Not found (invalid ID)
  - Invalid data (missing fields, validation errors)
  - Duplicate entries (if applicable)

## Test Types
- **Positive Tests:**
  - Verify correct behavior for valid inputs (e.g., book is created, updated, deleted, fetched).
- **Negative Tests:**
  - Verify correct error handling for invalid inputs (e.g., throw ResourceNotFoundException, validation errors).

## Best Practices
- Use JUnit 5 for test structure and assertions.
- Use Mockito to mock dependencies (e.g., BookRepository).
- Name tests descriptively (e.g., shouldReturnBookWhenIdExists, shouldThrowExceptionWhenBookNotFound).
- Test both normal and edge cases.
- Keep tests independent and focused on one behavior.

## Example Test Cases
- shouldCreateBookWithValidData
- shouldReturnBookWhenIdExists
- shouldThrowResourceNotFoundExceptionWhenIdDoesNotExist
- shouldUpdateBookSuccessfully
- shouldDeleteBookSuccessfully
- shouldThrowValidationExceptionForInvalidData

## How to Run
- Use `mvn test` or your IDE to run all unit tests.
- Review results and JaCoCo coverage report for completeness.

## Why This Matters
- High test coverage in BookService ensures your core business logic is robust and safe to change.
- Stakeholders can trust the API to behave correctly in all scenarios.

---

*Update this document as you add new features or discover new edge cases to test.*
