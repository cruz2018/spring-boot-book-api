# Book API Test Strategy

## Overview
This document outlines the testing strategy for the Book API project.

---

## Test Pyramid

```
        /\
       /  \     E2E Tests (Few)
      /____\
     /      \   Integration Tests (Some)
    /________\
   /          \ Unit Tests (Many)
  /__________\
```

---

## Test Types

### 1. Unit Tests
**Location**: `src/test/java/com/example/bookapi/unit/`

**Purpose**: Test individual components in isolation

**Coverage**:
- BookService methods
- Validation logic
- Business rules

**Status**: 🚧 Planned (BOOK-103)

---

### 2. Integration Tests
**Location**: `src/test/java/com/example/bookapi/integration/`

**Purpose**: Test full HTTP request/response cycle

**Coverage**:
- ✅ Create book (POST)
- ✅ Get book by ID (GET)
- 🚧 Update book (PUT)
- 🚧 Delete book (DELETE)
- 🚧 Validation errors (400 responses)
- 🚧 Not found errors (404 responses)

**Status**: 🚧 In Progress (BOOK-102)

**Current Tests**: 2/10 complete

---

### 3. Manual Tests
**Location**: `docs/testing/MANUAL_TESTING.md`

**Purpose**: Manual verification using Postman

**Coverage**:
- All CRUD operations
- Validation scenarios
- Error handling
- Edge cases

**Status**: ✅ Documentation Complete

---

## Test Execution

### Running Automated Tests
```bash
# Run all tests
mvn test

# Run only unit tests
mvn test -Dtest=unit/**

# Run only integration tests
mvn test -Dtest=integration/**

# Run with coverage report
mvn clean test jacoco:report
```

### Running Manual Tests
1. Start application: `java -jar target/book-api-0.0.1-SNAPSHOT.jar`
2. Open Postman
3. Follow test cases in `docs/testing/MANUAL_TESTING.md`
4. Record results in the document

---

## Test Coverage Goals

| Component | Target Coverage | Current |
|-----------|----------------|---------|
| Controllers | 80% | ~40% |
| Services | 90% | 0% |
| Models | 100% | 100% |
| Overall | 85% | ~30% |

---

## Quality Gates

**Before merging code:**
- ✅ All unit tests pass
- ✅ All integration tests pass
- ✅ No compilation errors
- ✅ Code follows style guide
- ✅ Test coverage > 80%

---

## Future Improvements

### Short Term (Sprint 2)
- [ ] Complete integration tests (BOOK-102)
- [ ] Add unit tests for BookService (BOOK-103)
- [ ] Add test for GET all books

### Medium Term (Sprint 3)
- [ ] Add performance tests
- [ ] Add security tests
- [ ] Add API contract tests

### Long Term
- [ ] E2E tests with Selenium
- [ ] Load testing with JMeter
- [ ] Chaos engineering tests

---

## Test Data Management

**Test Isolation**: Each test creates its own data

**Clean Up**: In-memory HashMap resets between test classes

**Future**: When adding database, use `@Transactional` for rollback

---

## Continuous Integration

**Planned CI Pipeline:**
```
Commit → Build → Unit Tests → Integration Tests → Deploy to Test Environment
```

**Current Status**: Manual execution only

---

## Contact
For questions about testing strategy, contact the QA lead or Tech Lead.
