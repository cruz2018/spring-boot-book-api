# 🌐 Integration Testing Tasks

## Overview
Integration tests verify the full HTTP request/response cycle. They test Controller → Service → Repository with Spring Boot running.

**Current Status**: 3/10 tests complete

## Completed Tests ✅

### BookControllerIntegrationTest.java

- ✅ **Test 1**: testCreateAndGetBook
  - Full flow: POST → GET
  - Tests: Book creation and retrieval via HTTP
  
- ✅ **Test 2**: testCreateBook_Success
  - POST with all fields including genre
  - Tests: Complete book creation
  
- ✅ **Test 3**: testGetBookById_Success
  - GET by ID with valid ID
  - Tests: Finding existing book

## To Do Tasks ⏳

### Test 4: testGetBookById_NotFound
**File**: `BookControllerIntegrationTest.java`

**What to Test**: GET /api/books/999 → 404

**Steps**:
```java
@Test
@Order(4)
void testGetBookById_NotFound() {
    System.out.println("\n========================================");
    System.out.println("📚 INTEGRATION TEST 4: Get Book Not Found (404)");
    System.out.println("========================================");
    
    // Send GET request with non-existent ID
    ResponseEntity<String> response = restTemplate.getForEntity(
        "/api/books/999",
        String.class
    );
    
    // Verify 404 status
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    
    System.out.println("✅ INTEGRATION TEST 4 PASSED\n");
}
```

**Expected**: HTTP 404

**Time**: 15 minutes

---

### Test 5: testUpdateBook_Success
**File**: `BookControllerIntegrationTest.java`

**What to Test**: PUT /api/books/{id} → 200

**Steps**:
```java
@Test
@Order(5)
void testUpdateBook_Success() {
    System.out.println("\n========================================");
    System.out.println("📚 INTEGRATION TEST 5: Update Book Success");
    System.out.println("========================================");
    
    // Create a book first
    Book book = new Book(null, "Original", "Author", "Genre");
    ResponseEntity<Book> createResponse = restTemplate.postForEntity(
        "/api/books",
        book,
        Book.class
    );
    Long bookId = createResponse.getBody().getId();
    
    // Update the book
    Book updated = new Book(null, "Updated Title", "New Author", "New Genre");
    restTemplate.put("/api/books/" + bookId, updated);
    
    // Verify update
    ResponseEntity<Book> getResponse = restTemplate.getForEntity(
        "/api/books/" + bookId,
        Book.class
    );
    
    assertThat(getResponse.getBody().getTitle()).isEqualTo("Updated Title");
    assertThat(getResponse.getBody().getAuthor()).isEqualTo("New Author");
    
    System.out.println("✅ INTEGRATION TEST 5 PASSED\n");
}
```

**Expected**: HTTP 200, updated book

**Time**: 20-25 minutes

---

### Test 6: testUpdateBook_NotFound
**File**: `BookControllerIntegrationTest.java`

**What to Test**: PUT /api/books/999 → 404

**Steps**:
```java
@Test
@Order(6)
void testUpdateBook_NotFound() {
    System.out.println("\n========================================");
    System.out.println("📚 INTEGRATION TEST 6: Update Book Not Found (404)");
    System.out.println("========================================");
    
    // Try to update non-existent book
    Book book = new Book(null, "Title", "Author", "Genre");
    
    try {
        restTemplate.put("/api/books/999", book);
        fail("Should have thrown exception");
    } catch (HttpClientErrorException e) {
        assertThat(e.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
    
    System.out.println("✅ INTEGRATION TEST 6 PASSED\n");
}
```

**Expected**: HTTP 404

**Time**: 15 minutes

---

### Test 7: testDeleteBook_Success
**File**: `BookControllerIntegrationTest.java`

**What to Test**: DELETE /api/books/{id} → 204

**Steps**:
```java
@Test
@Order(7)
void testDeleteBook_Success() {
    System.out.println("\n========================================");
    System.out.println("📚 INTEGRATION TEST 7: Delete Book Success");
    System.out.println("========================================");
    
    // Create a book
    Book book = new Book(null, "To Delete", "Author", "Genre");
    ResponseEntity<Book> createResponse = restTemplate.postForEntity(
        "/api/books",
        book,
        Book.class
    );
    Long bookId = createResponse.getBody().getId();
    
    // Delete the book
    restTemplate.delete("/api/books/" + bookId);
    
    // Verify deletion - should get 404
    try {
        restTemplate.getForEntity("/api/books/" + bookId, Book.class);
        fail("Should have thrown exception");
    } catch (HttpClientErrorException e) {
        assertThat(e.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
    
    System.out.println("✅ INTEGRATION TEST 7 PASSED\n");
}
```

**Expected**: HTTP 204, then 404 on GET

**Time**: 20 minutes

---

### Test 8: testDeleteBook_NotFound
**File**: `BookControllerIntegrationTest.java`

**What to Test**: DELETE /api/books/999 → 404

**Steps**:
```java
@Test
@Order(8)
void testDeleteBook_NotFound() {
    System.out.println("\n========================================");
    System.out.println("📚 INTEGRATION TEST 8: Delete Book Not Found (404)");
    System.out.println("========================================");
    
    // Try to delete non-existent book
    try {
        restTemplate.delete("/api/books/999");
        fail("Should have thrown exception");
    } catch (HttpClientErrorException e) {
        assertThat(e.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
    
    System.out.println("✅ INTEGRATION TEST 8 PASSED\n");
}
```

**Expected**: HTTP 404

**Time**: 10 minutes

---

### Test 9: testCreateBook_MissingTitle
**File**: `BookControllerIntegrationTest.java`

**What to Test**: POST with missing title → 400

**Steps**:
```java
@Test
@Order(9)
void testCreateBook_MissingTitle() {
    System.out.println("\n========================================");
    System.out.println("📚 INTEGRATION TEST 9: Create Book Missing Title (400)");
    System.out.println("========================================");
    
    // Create book without title
    Book book = new Book(null, null, "Author", "Genre");
    
    try {
        restTemplate.postForEntity("/api/books", book, Book.class);
        fail("Should have thrown exception");
    } catch (HttpClientErrorException e) {
        assertThat(e.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }
    
    System.out.println("✅ INTEGRATION TEST 9 PASSED\n");
}
```

**Expected**: HTTP 400 with validation error

**Time**: 15 minutes

**Note**: Requires validation to be implemented first!

---

### Test 10: testCreateBook_InvalidData
**File**: `BookControllerIntegrationTest.java`

**What to Test**: POST with invalid data → 400

**Steps**:
```java
@Test
@Order(10)
void testCreateBook_InvalidData() {
    System.out.println("\n========================================");
    System.out.println("📚 INTEGRATION TEST 10: Create Book Invalid Data (400)");
    System.out.println("========================================");
    
    // Create book with title too long (> 200 chars)
    String longTitle = "A".repeat(201);
    Book book = new Book(null, longTitle, "Author", "Genre");
    
    try {
        restTemplate.postForEntity("/api/books", book, Book.class);
        fail("Should have thrown exception");
    } catch (HttpClientErrorException e) {
        assertThat(e.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }
    
    System.out.println("✅ INTEGRATION TEST 10 PASSED\n");
}
```

**Expected**: HTTP 400 with validation error

**Time**: 15 minutes

**Note**: Requires validation to be implemented first!

---

## Test Structure

Every integration test follows this pattern:

```java
@Test
@Order(X)
void testEndpoint_Scenario_ExpectedStatusCode() {
    System.out.println("\n========================================");
    System.out.println("📚 INTEGRATION TEST X: Description");
    System.out.println("========================================");
    
    // Make HTTP request
    ResponseEntity<Type> response = restTemplate...
    
    // Verify response
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.XXX);
    assertThat(response.getBody()...).isEqualTo(...);
    
    System.out.println("✅ INTEGRATION TEST X PASSED\n");
}
```

## TestRestTemplate Methods

```java
// GET request
ResponseEntity<Book> response = restTemplate.getForEntity(
    "/api/books/1", 
    Book.class
);

// POST request
ResponseEntity<Book> response = restTemplate.postForEntity(
    "/api/books", 
    book, 
    Book.class
);

// PUT request
restTemplate.put("/api/books/1", book);

// DELETE request
restTemplate.delete("/api/books/1");

// With headers
HttpHeaders headers = new HttpHeaders();
headers.setContentType(MediaType.APPLICATION_JSON);
HttpEntity<Book> request = new HttpEntity<>(book, headers);
ResponseEntity<Book> response = restTemplate.exchange(
    "/api/books", 
    HttpMethod.POST, 
    request, 
    Book.class
);
```

## HTTP Status Codes

| Code | Name | When |
|------|------|------|
| 200 | OK | Successful GET, PUT |
| 201 | Created | Successful POST |
| 204 | No Content | Successful DELETE |
| 400 | Bad Request | Validation error |
| 404 | Not Found | Resource doesn't exist |
| 500 | Server Error | Unexpected error |

## Running Tests

### All Integration Tests
```bash
mvn test -Dtest=BookControllerIntegrationTest
```

### Specific Test
```bash
mvn test -Dtest=BookControllerIntegrationTest#testGetBookById_NotFound
```

### Run with Server Logs
Tests automatically start/stop Spring Boot server

## Success Criteria

✅ All 10 tests pass  
✅ Tests run in order (1-10)  
✅ Each test has emoji output  
✅ Tests cover all endpoints  
✅ Tests cover all status codes  
✅ Error cases tested (404, 400)

## Dependencies

### Tests 4-8: Basic CRUD
- Only requires existing code
- Can implement immediately

### Tests 9-10: Validation
- Requires validation implementation first
- See: `docs/backend-tasks/02-validation.md`

## Tips

1. **Use try-catch for errors** - Exceptions thrown for 4xx/5xx
2. **Test in order** - Later tests may depend on earlier ones
3. **Check status codes** - Primary verification for HTTP tests
4. **Verify response body** - Don't just check status
5. **Clean up after tests** - Integration tests can affect each other

## Next Steps

After completing all 10 integration tests:
1. Run full test suite (unit + integration)
2. Add E2E tests for complete workflows
3. Test with real database
4. Add performance tests

---

**Last Updated**: December 24, 2025  
**Status**: Tests 1-3 complete, Tests 4-10 pending
