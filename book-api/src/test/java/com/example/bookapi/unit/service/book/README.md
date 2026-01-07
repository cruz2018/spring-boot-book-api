## Book Service Unit Test Organization

This folder contains unit tests for the BookService, organized by CRUD operation for clarity and maintainability.

### Structure

- `create/` — Tests for book creation logic (e.g., BookServiceCreateTest.java)
- `read/`   — Tests for book reading/fetching logic (e.g., BookServiceReadTest.java)
- `update/` — (To be added) Tests for book update logic
- `delete/` — (To be added) Tests for book deletion logic
- `BookServiceTest.java` — (Optional) Integration or grouped tests

### Conventions

- Each test class targets a single responsibility.
- Use Mockito for mocking dependencies.
- Use AssertJ and JUnit 5 for assertions and test structure.
- Add/update/delete folders as the service evolves.

---
_Keep this README updated as you add more tests or refactor the structure._# BookService Unit Tests (book)

This folder contains all unit tests for the BookService class and related book features.

## Organization
- Place all BookService-related test files here (e.g., BookServiceTest.java, BookServiceEdgeCasesTest.java).
- Add documentation and notes for coverage and strategy.

## Best Practices
- Use JUnit 5 and Mockito
- Name tests clearly and keep them focused
- Document edge cases and coverage

This structure helps QA and developers keep tests organized and maintainable.