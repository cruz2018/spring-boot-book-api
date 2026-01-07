# US-006: BookService Unit Testing

## User Story
**As a** backend developer  
**I want** comprehensive unit tests for the BookService class  
**So that** I can ensure all business logic is reliable, maintainable, and easy to refactor

## Acceptance Criteria
- [ ] All CRUD methods in BookService (create, get, update, delete) are covered by unit tests
- [ ] Both success and error scenarios are tested (e.g., not found, invalid data)
- [ ] Tests use JUnit 5 and Mockito for mocking dependencies
- [ ] Tests are organized in a dedicated folder for service unit tests
- [ ] Coverage report shows improved coverage for BookService

## Technical Tasks
- Create unit test class BookServiceTest.java
- Add tests for each public method in BookService
- Mock BookRepository to isolate service logic
- Validate error handling (ResourceNotFoundException, validation errors)
- Document strategy and results in QA/unit/service/README.md

## Business Value
**Priority:** High  
**Story Points:** 5

Ensures core business logic is robust, reduces bugs, and increases confidence in future changes.

## Status
🟡 **IN PROGRESS** - Folder and strategy created, tests to be implemented

## Related Files
- `src/test/java/com/example/bookapi/unit/service/BookServiceTest.java` (NEW)
- `src/test/java/com/example/bookapi/unit/service/README.md` (Update)
- `QA/unit/BookService-Unit-Testing-Strategy.md` (Reference)
