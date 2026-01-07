# 📚 Book API Documentation

## Project Overview

A RESTful API for managing books, built with Spring Boot. This project is designed for learning backend development with Java.

**Tech Stack**:
- Java 17
- Spring Boot 3.2.0
- Maven 3.9.12
- JUnit 5 & AssertJ (Testing)
- H2 Database (Future)

---

## 📁 Documentation Structure

### [Backend Development Tasks](backend-tasks/)
Tasks for implementing backend features:
- Database integration (H2, JPA)
- Validation rules
- Exception handling
- API documentation (Swagger)
- Configuration & profiles
- Security basics

### [Unit Testing Tasks](unit-testing-tasks/)
Tasks for testing business logic in isolation:
- Tests 1-6: ✅ Complete (CREATE, READ)
- Tests 7-10: ⏳ Pending (UPDATE, DELETE)
- 10 total tests planned
- Target: < 1 second execution

### [Integration Testing Tasks](integration-testing-tasks/)
Tasks for testing HTTP endpoints:
- Tests 1-3: ✅ Complete (Basic CRUD)
- Tests 4-10: ⏳ Pending (Errors, validation)
- 10 total tests planned
- Target: Cover all endpoints & status codes

### [E2E Testing Tasks](e2e-testing-tasks/)
Tasks for testing complete workflows:
- Test 1: Complete book lifecycle
- Test 2: Multiple books management
- Test 3: Error recovery
- 3 total tests planned

---

## 🚀 Quick Start

### Run Application
```bash
cd C:\Users\mvferreira\Documents\java_project\book-api
mvn spring-boot:run
```

### Run All Tests
```bash
mvn test
```

### Run Specific Test Suite
```bash
# Unit tests only
mvn test -Dtest=BookServiceUnitTest

# Integration tests only
mvn test -Dtest=BookControllerIntegrationTest

# E2E tests only (future)
mvn test -Dtest=BookE2ETest
```

### Run Single Test
```bash
mvn test -Dtest=BookServiceUnitTest#testCreateBook_Success
```

---

## 📊 Project Status

### Completed ✅
- REST API with 5 endpoints
- BookController (API layer)
- BookService (Business logic)
- Book model
- 6 unit tests (CREATE, READ operations)
- 3 integration tests (Basic CRUD)
- Comprehensive code documentation

### In Progress ⏳
- Unit tests for UPDATE/DELETE (4 remaining)
- Integration tests for errors (7 remaining)

### Planned 📋
- E2E tests (3 tests)
- Database integration (H2)
- Validation rules
- Exception handling
- API documentation (Swagger)

---

## 🏗️ Architecture

```
┌─────────────────────────────────────┐
│         BookController              │  ← REST API Layer
│  - GET, POST, PUT, DELETE           │     (HTTP endpoints)
└─────────────┬───────────────────────┘
              │
┌─────────────▼───────────────────────┐
│          BookService                │  ← Business Logic Layer
│  - CRUD operations                  │     (HashMap storage)
│  - ID generation (AtomicLong)       │
└─────────────┬───────────────────────┘
              │
┌─────────────▼───────────────────────┐
│            Book                     │  ← Model/Entity
│  - id, title, author, genre         │     (Data structure)
└─────────────────────────────────────┘
```

---

## 🧪 Testing Strategy

### Test Types

| Type | Count | Purpose | Speed |
|------|-------|---------|-------|
| **Unit** | 10 | Test business logic | < 1 sec |
| **Integration** | 10 | Test HTTP endpoints | ~5-10 sec |
| **E2E** | 3 | Test workflows | ~10-15 sec |

### Test Coverage Goals
- **Unit Tests**: 80%+ code coverage
- **Integration Tests**: All endpoints + status codes
- **E2E Tests**: Critical user journeys

---

## 📝 API Endpoints

### Books API

| Method | Endpoint | Description | Status Code |
|--------|----------|-------------|-------------|
| GET | `/api/books` | Get all books | 200 |
| GET | `/api/books/{id}` | Get book by ID | 200, 404 |
| POST | `/api/books` | Create new book | 201, 400 |
| PUT | `/api/books/{id}` | Update book | 200, 404, 400 |
| DELETE | `/api/books/{id}` | Delete book | 204, 404 |

### Example Requests

**Create Book**:
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title":"Clean Code","author":"Robert Martin","genre":"Programming"}'
```

**Get All Books**:
```bash
curl http://localhost:8080/api/books
```

**Get Book by ID**:
```bash
curl http://localhost:8080/api/books/1
```

**Update Book**:
```bash
curl -X PUT http://localhost:8080/api/books/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Updated Title","author":"Author","genre":"Genre"}'
```

**Delete Book**:
```bash
curl -X DELETE http://localhost:8080/api/books/1
```

---

## 🎯 Learning Path

### Week 1-2: Testing Foundations
- [ ] Complete unit tests (Tests 7-10)
- [ ] Complete integration tests (Tests 4-10)
- [ ] Understand test patterns (AAA, assertions)

### Week 3-4: Database & JPA
- [ ] Add H2 database
- [ ] Learn JPA annotations
- [ ] Create BookRepository
- [ ] Update tests for database

### Week 5-6: Error Handling & Validation
- [ ] Add custom exceptions
- [ ] Add @ControllerAdvice
- [ ] Add validation rules
- [ ] Test error scenarios

### Week 7-8: Documentation & Best Practices
- [ ] Add Swagger/OpenAPI
- [ ] Add logging
- [ ] Add configuration profiles
- [ ] Write E2E tests

---

## 💡 Key Concepts

### REST Principles
- **Resource-based** - URLs represent resources (/api/books)
- **HTTP methods** - GET, POST, PUT, DELETE for operations
- **Status codes** - 200 (OK), 201 (Created), 404 (Not Found), etc.
- **Stateless** - Each request is independent

### Testing Principles
- **Arrange-Act-Assert** - Test structure pattern
- **Test isolation** - Tests don't affect each other
- **Test pyramid** - Many unit tests, few E2E tests
- **Fast feedback** - Unit tests run in milliseconds

### Spring Boot Patterns
- **Dependency Injection** - @Autowired
- **Layered architecture** - Controller → Service → Repository
- **Annotations** - @RestController, @Service, @Repository
- **Convention over configuration** - Minimal setup

---

## 📚 Resources

### Official Documentation
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [JUnit 5](https://junit.org/junit5/docs/current/user-guide/)
- [AssertJ](https://assertj.github.io/doc/)

### Tutorials
- [Building REST APIs with Spring Boot](https://spring.io/guides/tutorials/rest/)
- [Testing Spring Boot Applications](https://spring.io/guides/gs/testing-web/)
- [REST API Best Practices](https://restfulapi.net/)

---

## 🤝 Contributing

This is a learning project. Feel free to:
- Experiment with code
- Add new features
- Improve tests
- Try different implementations

---

## 📞 Support

For questions or issues:
1. Check documentation in `/docs` folder
2. Review code comments
3. Run tests to verify behavior
4. Refer to official Spring Boot docs

---

**Last Updated**: December 24, 2025  
**Version**: 1.0.0  
**Author**: Learning Backend Development
