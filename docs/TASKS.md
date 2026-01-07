# 📋 Book API - Development Tasks

## Current Status Overview

### ✅ Completed
- REST API with 5 endpoints (BookController)
- Business logic layer (BookService)
- In-memory storage (HashMap)
- 3 Integration tests (CREATE, GET operations)
- 6 Unit tests (createBook, getAllBooks, getBookById)
- Comprehensive code documentation

### ⏳ In Progress
- Complete test coverage

### ❌ Not Started
- Database integration
- Advanced error handling
- API documentation

---

## 🔧 Backend Development Tasks

### Priority 1: Core Features
- [ ] **Task 1.1**: Add Database (H2)
  - Replace HashMap with H2 in-memory database
  - Learn JPA (Java Persistence API)
  - Add @Entity annotation to Book model
  - Create BookRepository with @Repository
  - Update BookService to use repository
  - **Why**: Real backend systems use databases, not HashMap
  - **Skills**: JPA, Hibernate, @Entity, @Repository

- [ ] **Task 1.2**: Complete CRUD Operations
  - Verify UPDATE endpoint works correctly
  - Verify DELETE endpoint works correctly
  - Test all edge cases
  - **Why**: Full CRUD is standard for REST APIs
  - **Skills**: HTTP methods (PUT, DELETE)

- [ ] **Task 1.3**: Add Validation
  - Make @Valid actually work with error messages
  - Add custom validation rules (e.g., title min/max length)
  - Handle validation errors properly
  - Return clear error messages to client
  - **Why**: Prevent bad data from entering system
  - **Skills**: @Valid, @NotBlank, @Size, ConstraintViolation

### Priority 2: Error Handling
- [ ] **Task 2.1**: Create Custom Exceptions
  - Create BookNotFoundException
  - Create InvalidBookDataException
  - **Why**: Better error communication
  - **Skills**: Custom exceptions, exception hierarchy

- [ ] **Task 2.2**: Add Global Exception Handler
  - Create @ControllerAdvice class
  - Handle all exceptions in one place
  - Return proper HTTP status codes (404, 400, 500)
  - Return consistent error response format
  - **Why**: Professional error handling
  - **Skills**: @ControllerAdvice, @ExceptionHandler

### Priority 3: API Documentation
- [ ] **Task 3.1**: Add Swagger/OpenAPI
  - Add Swagger dependency to pom.xml
  - Configure Swagger UI
  - Access interactive API docs at /swagger-ui.html
  - **Why**: API documentation for developers
  - **Skills**: Swagger, OpenAPI, API documentation

- [ ] **Task 3.2**: Add API Annotations
  - Add @Operation, @ApiResponse annotations
  - Document request/response examples
  - Document error codes
  - **Why**: Clear API contract
  - **Skills**: Swagger annotations

### Priority 4: Configuration & Best Practices
- [ ] **Task 4.1**: Application Configuration
  - Use application.properties for config
  - Add profiles (dev, test, prod)
  - Configure logging levels
  - **Why**: Environment-specific settings
  - **Skills**: Spring Boot configuration, profiles

- [ ] **Task 4.2**: Add Logging
  - Add SLF4J/Logback logging
  - Log important operations (create, update, delete)
  - Log errors with context
  - **Why**: Debugging and monitoring
  - **Skills**: SLF4J, Logback, logging best practices

- [ ] **Task 4.3**: Security Basics
  - Add Spring Security
  - Add basic authentication
  - Protect endpoints
  - **Why**: Production APIs need security
  - **Skills**: Spring Security, authentication

---

## 🧪 Unit Testing Tasks

### Completed ✅
- ✅ Test 1: testCreateBook_Success
- ✅ Test 2: testCreateBook_GeneratesSequentialIds
- ✅ Test 3: testGetAllBooks_EmptyList
- ✅ Test 4: testGetAllBooks_WithBooks
- ✅ Test 5: testGetBookById_Success
- ✅ Test 6: testGetBookById_NotFound

### To Do ⏳
- [ ] **Test 7**: testUpdateBook_Success
  - ARRANGE: Create a book, then update it
  - ACT: Call bookService.updateBook(id, updatedBook)
  - ASSERT: Optional.isPresent(), title changed, author changed
  - **Why**: Verify UPDATE works correctly
  - **File**: BookServiceUnitTest.java

- [ ] **Test 8**: testUpdateBook_NotFound
  - ARRANGE: Use non-existent ID (999)
  - ACT: Call bookService.updateBook(999, book)
  - ASSERT: Optional.isEmpty()
  - **Why**: Verify UPDATE handles missing books
  - **File**: BookServiceUnitTest.java

- [ ] **Test 9**: testDeleteBook_Success
  - ARRANGE: Create a book
  - ACT: Call bookService.deleteBook(id)
  - ASSERT: Returns true, book no longer exists
  - **Why**: Verify DELETE works correctly
  - **File**: BookServiceUnitTest.java

- [ ] **Test 10**: testDeleteBook_NotFound
  - ARRANGE: Use non-existent ID (999)
  - ACT: Call bookService.deleteBook(999)
  - ASSERT: Returns false
  - **Why**: Verify DELETE handles missing books
  - **File**: BookServiceUnitTest.java

### Advanced Unit Tests (Future)
- [ ] Test edge cases: null values, empty strings
- [ ] Test concurrent access (multiple threads)
- [ ] Test performance with large datasets
- [ ] Mock dependencies when database is added

---

## 🌐 Integration Testing Tasks

### Completed ✅
- ✅ Test 1: testCreateAndGetBook - Full flow (POST → GET)
- ✅ Test 2: testCreateBook_Success - Create with genre
- ✅ Test 3: testGetBookById_Success - Find by ID

### To Do ⏳
- [ ] **Test 4**: testGetBookById_NotFound (404)
  - Send GET /api/books/999
  - Expect HTTP 404
  - Verify error message
  - **Why**: Test error handling
  - **File**: BookControllerIntegrationTest.java

- [ ] **Test 5**: testUpdateBook_Success (200)
  - Create book → Update book → Verify changes
  - Send PUT /api/books/1
  - Expect HTTP 200
  - **Why**: Test UPDATE endpoint
  - **File**: BookControllerIntegrationTest.java

- [ ] **Test 6**: testUpdateBook_NotFound (404)
  - Send PUT /api/books/999
  - Expect HTTP 404
  - **Why**: Test UPDATE error handling
  - **File**: BookControllerIntegrationTest.java

- [ ] **Test 7**: testDeleteBook_Success (204)
  - Create book → Delete book → Verify deletion
  - Send DELETE /api/books/1
  - Expect HTTP 204
  - **Why**: Test DELETE endpoint
  - **File**: BookControllerIntegrationTest.java

- [ ] **Test 8**: testDeleteBook_NotFound (404)
  - Send DELETE /api/books/999
  - Expect HTTP 404
  - **Why**: Test DELETE error handling
  - **File**: BookControllerIntegrationTest.java

- [ ] **Test 9**: testCreateBook_MissingTitle (400)
  - Send POST with book missing title
  - Expect HTTP 400
  - Verify validation error message
  - **Why**: Test validation
  - **File**: BookControllerIntegrationTest.java

- [ ] **Test 10**: testCreateBook_InvalidData (400)
  - Send POST with invalid data (empty strings, too long)
  - Expect HTTP 400
  - **Why**: Test data validation
  - **File**: BookControllerIntegrationTest.java

### Advanced Integration Tests (Future)
- [ ] Test pagination (GET /api/books?page=1&size=10)
- [ ] Test filtering (GET /api/books?genre=Fiction)
- [ ] Test sorting (GET /api/books?sort=title)
- [ ] Test concurrent requests
- [ ] Test with database transactions

---

## 🔄 End-to-End (E2E) Testing Tasks

### What is E2E Testing?
E2E tests simulate real user scenarios from start to finish. They test the entire system including:
- Frontend (if you add one)
- Backend API
- Database
- External services

### To Do ⏳
- [ ] **E2E Test 1**: Complete Book Lifecycle
  - Scenario: Create → Read → Update → Delete a book
  - Steps:
    1. POST /api/books (create)
    2. GET /api/books/{id} (verify created)
    3. PUT /api/books/{id} (update)
    4. GET /api/books/{id} (verify updated)
    5. DELETE /api/books/{id} (delete)
    6. GET /api/books/{id} (verify 404)
  - **Why**: Test complete user workflow
  - **File**: BookE2ETest.java (to create)

- [ ] **E2E Test 2**: Multiple Books Management
  - Scenario: Manage a library of books
  - Steps:
    1. Create 5 books
    2. GET /api/books (verify all 5)
    3. Update 2 books
    4. Delete 1 book
    5. GET /api/books (verify 4 remaining)
  - **Why**: Test realistic usage
  - **File**: BookE2ETest.java

- [ ] **E2E Test 3**: Error Recovery
  - Scenario: Handle errors gracefully
  - Steps:
    1. Try to GET non-existent book (404)
    2. Try to UPDATE non-existent book (404)
    3. Try to CREATE invalid book (400)
    4. Verify system still works after errors
  - **Why**: Test error resilience
  - **File**: BookE2ETest.java

### Advanced E2E Tests (Future)
- [ ] Test with frontend application
- [ ] Test with real database (PostgreSQL)
- [ ] Test with authentication/authorization
- [ ] Performance testing under load
- [ ] Security testing (SQL injection, XSS)

---

## 📊 Testing Best Practices

### Test Coverage Goals
- **Unit Tests**: 80%+ code coverage
  - Test every method in BookService
  - Test all branches (if/else)
  - Test edge cases

- **Integration Tests**: All endpoints + error codes
  - Test all HTTP methods (GET, POST, PUT, DELETE)
  - Test all status codes (200, 201, 204, 400, 404)
  - Test request/response formats

- **E2E Tests**: Critical user journeys
  - Test most common workflows
  - Test error scenarios
  - Test system integration

### Test Naming Convention
```
testMethodName_Scenario_ExpectedResult

Examples:
- testCreateBook_Success_ReturnsBookWithId
- testGetBookById_NotFound_ReturnsEmptyOptional
- testUpdateBook_ValidData_ReturnsUpdatedBook
```

### Test Organization
```
src/test/java/
├── integration/          # Integration tests (@SpringBootTest)
│   └── BookControllerIntegrationTest.java
├── unit/                 # Unit tests (no Spring)
│   └── BookServiceUnitTest.java
└── e2e/                  # End-to-end tests (future)
    └── BookE2ETest.java
```

---

## 🎯 Learning Path

### Week 1-2: Testing Foundations
1. Complete all unit tests (Tests 7-10)
2. Complete all integration tests (Tests 4-10)
3. Understand ARRANGE-ACT-ASSERT pattern
4. Understand test isolation

### Week 3-4: Database & JPA
1. Add H2 database
2. Learn JPA annotations (@Entity, @Id, @GeneratedValue)
3. Create BookRepository
4. Update tests for database

### Week 5-6: Error Handling & Validation
1. Add custom exceptions
2. Add @ControllerAdvice
3. Add validation rules
4. Test error scenarios

### Week 7-8: Documentation & Best Practices
1. Add Swagger/OpenAPI
2. Add logging
3. Add configuration profiles
4. Write E2E tests

---

## 📝 Notes

### Important Concepts to Master
- **SOLID Principles**: Single Responsibility, Dependency Injection
- **REST Best Practices**: HTTP methods, status codes, idempotency
- **Testing Pyramid**: Many unit tests, some integration tests, few E2E tests
- **TDD (Test-Driven Development)**: Write tests first, then code

### Resources
- Spring Boot Documentation: https://spring.io/projects/spring-boot
- JUnit 5 User Guide: https://junit.org/junit5/docs/current/user-guide/
- AssertJ Documentation: https://assertj.github.io/doc/
- REST API Best Practices: https://restfulapi.net/

---

## 🚀 Quick Start Guide

### Run All Tests
```bash
mvn test
```

### Run Only Unit Tests
```bash
mvn test -Dtest=BookServiceUnitTest
```

### Run Only Integration Tests
```bash
mvn test -Dtest=BookControllerIntegrationTest
```

### Run Specific Test
```bash
mvn test -Dtest=BookServiceUnitTest#testCreateBook_Success
```

### Check Test Coverage
```bash
mvn clean test jacoco:report
```
(Need to add JaCoCo plugin to pom.xml first)

---

**Last Updated**: December 24, 2025
**Next Task**: Complete Unit Tests #7-10 (UPDATE and DELETE operations)
