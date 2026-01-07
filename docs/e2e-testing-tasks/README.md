# 🔄 End-to-End (E2E) Testing Tasks

## Overview
E2E tests simulate complete user workflows from start to finish. They test the entire system as a user would interact with it.

**Current Status**: 0/3 tests planned

## What is E2E Testing?

### Difference from Integration Tests

| Type | Scope | Example |
|------|-------|---------|
| **Unit Test** | Single method | Test `createBook()` in isolation |
| **Integration Test** | Single endpoint | Test `POST /api/books` returns 201 |
| **E2E Test** | Complete workflow | Create → Read → Update → Delete book |

### E2E Test Characteristics
- ✅ Tests multiple endpoints in sequence
- ✅ Simulates real user scenarios
- ✅ Verifies system works end-to-end
- ✅ Tests data flows between operations
- ✅ Catches integration issues

## To Do Tasks ⏳

### Test 1: Complete Book Lifecycle
**File**: `BookE2ETest.java` (to create)

**Scenario**: Create → Read → Update → Delete a book (full CRUD cycle)

**Steps**:
```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BookE2ETest {
    
    @Autowired
    private TestRestTemplate restTemplate;
    
    @Test
    @Order(1)
    @DisplayName("E2E: Complete Book Lifecycle")
    void testCompleteBookLifecycle() {
        System.out.println("\n========================================");
        System.out.println("🔄 E2E TEST 1: Complete Book Lifecycle");
        System.out.println("========================================");
        
        // STEP 1: Create a book
        System.out.println("\n📝 Step 1: Creating book...");
        Book newBook = new Book(null, "E2E Test Book", "Test Author", "Testing");
        ResponseEntity<Book> createResponse = restTemplate.postForEntity(
            "/api/books",
            newBook,
            Book.class
        );
        assertThat(createResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long bookId = createResponse.getBody().getId();
        System.out.println("✅ Book created with ID: " + bookId);
        
        // STEP 2: Read the book
        System.out.println("\n🔍 Step 2: Reading book...");
        ResponseEntity<Book> getResponse = restTemplate.getForEntity(
            "/api/books/" + bookId,
            Book.class
        );
        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(getResponse.getBody().getTitle()).isEqualTo("E2E Test Book");
        System.out.println("✅ Book retrieved: " + getResponse.getBody().getTitle());
        
        // STEP 3: Update the book
        System.out.println("\n✏️ Step 3: Updating book...");
        Book updatedBook = new Book(null, "Updated E2E Book", "Updated Author", "Testing");
        restTemplate.put("/api/books/" + bookId, updatedBook);
        
        // Verify update
        ResponseEntity<Book> getUpdatedResponse = restTemplate.getForEntity(
            "/api/books/" + bookId,
            Book.class
        );
        assertThat(getUpdatedResponse.getBody().getTitle()).isEqualTo("Updated E2E Book");
        System.out.println("✅ Book updated: " + getUpdatedResponse.getBody().getTitle());
        
        // STEP 4: Delete the book
        System.out.println("\n🗑️ Step 4: Deleting book...");
        restTemplate.delete("/api/books/" + bookId);
        System.out.println("✅ Book deleted");
        
        // STEP 5: Verify deletion
        System.out.println("\n🔍 Step 5: Verifying deletion...");
        try {
            restTemplate.getForEntity("/api/books/" + bookId, Book.class);
            fail("Should have thrown 404");
        } catch (HttpClientErrorException e) {
            assertThat(e.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
            System.out.println("✅ Book no longer exists (404)");
        }
        
        System.out.println("\n🎉 E2E TEST 1 PASSED\n");
    }
}
```

**Verifies**:
- Create works and generates ID
- Read finds the created book
- Update modifies the book
- Delete removes the book
- Deleted book returns 404

**Time**: 30-40 minutes

---

### Test 2: Multiple Books Management
**File**: `BookE2ETest.java`

**Scenario**: Manage a library of multiple books

**Steps**:
```java
@Test
@Order(2)
@DisplayName("E2E: Multiple Books Management")
void testMultipleBooksManagement() {
    System.out.println("\n========================================");
    System.out.println("🔄 E2E TEST 2: Multiple Books Management");
    System.out.println("========================================");
    
    // STEP 1: Create 5 books
    System.out.println("\n📝 Step 1: Creating 5 books...");
    List<Long> bookIds = new ArrayList<>();
    for (int i = 1; i <= 5; i++) {
        Book book = new Book(
            null, 
            "Book " + i, 
            "Author " + i, 
            "Genre " + i
        );
        ResponseEntity<Book> response = restTemplate.postForEntity(
            "/api/books",
            book,
            Book.class
        );
        bookIds.add(response.getBody().getId());
    }
    System.out.println("✅ Created 5 books");
    
    // STEP 2: Get all books
    System.out.println("\n🔍 Step 2: Retrieving all books...");
    ResponseEntity<Book[]> getAllResponse = restTemplate.getForEntity(
        "/api/books",
        Book[].class
    );
    assertThat(getAllResponse.getBody()).hasSize(5);
    System.out.println("✅ Retrieved 5 books");
    
    // STEP 3: Update 2 books
    System.out.println("\n✏️ Step 3: Updating 2 books...");
    Book updated1 = new Book(null, "Updated Book 1", "Author 1", "Genre 1");
    restTemplate.put("/api/books/" + bookIds.get(0), updated1);
    
    Book updated2 = new Book(null, "Updated Book 2", "Author 2", "Genre 2");
    restTemplate.put("/api/books/" + bookIds.get(1), updated2);
    System.out.println("✅ Updated 2 books");
    
    // STEP 4: Delete 1 book
    System.out.println("\n🗑️ Step 4: Deleting 1 book...");
    restTemplate.delete("/api/books/" + bookIds.get(4));
    System.out.println("✅ Deleted 1 book");
    
    // STEP 5: Verify 4 books remain
    System.out.println("\n🔍 Step 5: Verifying 4 books remain...");
    ResponseEntity<Book[]> finalResponse = restTemplate.getForEntity(
        "/api/books",
        Book[].class
    );
    assertThat(finalResponse.getBody()).hasSize(4);
    System.out.println("✅ 4 books remain");
    
    System.out.println("\n🎉 E2E TEST 2 PASSED\n");
}
```

**Verifies**:
- Multiple creates work correctly
- Get all returns all books
- Updates work on multiple books
- Deletes work correctly
- Book count is accurate

**Time**: 35-45 minutes

---

### Test 3: Error Recovery
**File**: `BookE2ETest.java`

**Scenario**: System handles errors gracefully and continues working

**Steps**:
```java
@Test
@Order(3)
@DisplayName("E2E: Error Recovery")
void testErrorRecovery() {
    System.out.println("\n========================================");
    System.out.println("🔄 E2E TEST 3: Error Recovery");
    System.out.println("========================================");
    
    // STEP 1: Try to get non-existent book (404)
    System.out.println("\n❌ Step 1: Attempting invalid GET...");
    try {
        restTemplate.getForEntity("/api/books/999", Book.class);
        fail("Should have thrown 404");
    } catch (HttpClientErrorException e) {
        assertThat(e.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        System.out.println("✅ Handled 404 correctly");
    }
    
    // STEP 2: Try to update non-existent book (404)
    System.out.println("\n❌ Step 2: Attempting invalid UPDATE...");
    Book book = new Book(null, "Title", "Author", "Genre");
    try {
        restTemplate.put("/api/books/999", book);
        fail("Should have thrown 404");
    } catch (HttpClientErrorException e) {
        assertThat(e.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        System.out.println("✅ Handled 404 correctly");
    }
    
    // STEP 3: Try to create invalid book (400)
    System.out.println("\n❌ Step 3: Attempting invalid CREATE...");
    Book invalidBook = new Book(null, null, "Author", "Genre");
    try {
        restTemplate.postForEntity("/api/books", invalidBook, Book.class);
        fail("Should have thrown 400");
    } catch (HttpClientErrorException e) {
        assertThat(e.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        System.out.println("✅ Handled validation error correctly");
    }
    
    // STEP 4: Verify system still works after errors
    System.out.println("\n✅ Step 4: Verifying system still works...");
    Book validBook = new Book(null, "Valid Book", "Author", "Genre");
    ResponseEntity<Book> response = restTemplate.postForEntity(
        "/api/books",
        validBook,
        Book.class
    );
    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
    System.out.println("✅ System recovered - book created successfully");
    
    System.out.println("\n🎉 E2E TEST 3 PASSED\n");
}
```

**Verifies**:
- 404 errors don't crash system
- 400 errors don't crash system
- System continues working after errors
- Error handling is consistent

**Time**: 25-30 minutes

---

## Test Structure

Create `BookE2ETest.java` in `src/test/java/com/example/bookapi/e2e/`:

```java
package com.example.bookapi.e2e;

import com.example.bookapi.Book;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.fail;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BookE2ETest {
    
    @Autowired
    private TestRestTemplate restTemplate;
    
    // Tests go here...
}
```

## Running E2E Tests

### All E2E Tests
```bash
mvn test -Dtest=BookE2ETest
```

### Specific E2E Test
```bash
mvn test -Dtest=BookE2ETest#testCompleteBookLifecycle
```

### All Tests (Unit + Integration + E2E)
```bash
mvn test
```

## Success Criteria

✅ All 3 E2E tests pass  
✅ Tests simulate real user workflows  
✅ Tests verify data flows between operations  
✅ Error recovery is verified  
✅ System state is consistent

## Best Practices

1. **Clean state** - Each test starts fresh
2. **Complete workflows** - Test full scenarios, not just parts
3. **Verify state** - Check system state after each operation
4. **Test errors** - Verify system recovers from errors
5. **Realistic data** - Use data similar to production

## Advanced E2E Tests (Future)

After completing basic E2E tests:

- [ ] **Concurrent users** - Multiple users at same time
- [ ] **Performance** - Load testing with many books
- [ ] **Security** - Authentication/authorization flows
- [ ] **Database persistence** - Test with real database
- [ ] **External services** - Test with mock external APIs

## Test Pyramid

```
       /\      E2E Tests (Few - Slow)
      /  \     3 tests - Complete workflows
     /____\    
    /      \   Integration Tests (Some - Medium)
   /        \  10 tests - Endpoints & HTTP
  /__________\ 
 /            \ Unit Tests (Many - Fast)
/______________\ 10 tests - Business logic
```

**Goal**: Many fast unit tests, fewer slow E2E tests

---

**Last Updated**: December 24, 2025  
**Status**: Not started (requires unit + integration tests complete first)
