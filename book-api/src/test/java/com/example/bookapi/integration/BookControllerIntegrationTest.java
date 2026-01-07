package com.example.bookapi.integration;

import com.example.bookapi.Book;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Integration tests for Book API Controller.
 * Tests the full HTTP request/response cycle.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class BookControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    // ================================================================
    // CRUD Operations - Happy Path Tests
    // ================================================================

    // Test #1: testCreateAndGetBook
    @Test
    @DisplayName("Should create and retrieve a book successfully")
    void testCreateAndGetBook() {
        System.out.println("\n========================================");
        System.out.println("📚 TEST 1: Create and Get Book");
        System.out.println("========================================");
        
        Book book = new Book(null, "Test Book", "Author", "Fiction");
        System.out.println("📝 Creating book: " + book.getTitle());
        ResponseEntity<Book> postResponse = restTemplate.postForEntity("/api/books", book, Book.class);
        assertThat(postResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        Book created = postResponse.getBody();
        assertThat(created).isNotNull();
        assertThat(created.getId()).isNotNull();
        assertThat(created.getTitle()).isEqualTo("Test Book");
        System.out.println("✅ Book created with ID: " + created.getId());

        System.out.println("🔍 Retrieving book by ID: " + created.getId());
        ResponseEntity<Book> getResponse = restTemplate.getForEntity("/api/books/" + created.getId(), Book.class);
        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(getResponse.getBody()).isNotNull();
        assertThat(getResponse.getBody().getTitle()).isEqualTo("Test Book");
        System.out.println("✅ Book retrieved successfully: " + getResponse.getBody().getTitle());
        System.out.println("✅ TEST 1 PASSED\n");
    }

    // Test #2: testCreateBook_Success
    @Test
    @DisplayName("Should create a book and return with book data including genre")
    void testCreateBook_Success() {
        System.out.println("\n========================================");
        System.out.println("📚 TEST 2: Create Book with Genre");
        System.out.println("========================================");
        
        // Arrange - create a new book with genre
        Book newBook = new Book(null, "1984", "George Orwell", "Dystopian Fiction");
        System.out.println("📝 Creating book: " + newBook.getTitle() + " (Genre: " + newBook.getGenre() + ")");

        // Act - send POST request to create the book
        ResponseEntity<Book> response = restTemplate.postForEntity("/api/books", newBook, Book.class);

        // Assert - verify the response
        System.out.println("\n🔍 Verifying response...");
        System.out.println("→ Checking status code...");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        System.out.println("  ✅ Status: " + response.getStatusCode());
        
        System.out.println("→ Checking response body exists...");
        assertThat(response.getBody()).isNotNull();
        System.out.println("  ✅ Response body is not null");
        
        System.out.println("→ Checking ID was generated...");
        assertThat(response.getBody().getId()).isNotNull();
        System.out.println("  ✅ ID generated: " + response.getBody().getId());
        
        System.out.println("→ Verifying Title field...");
        assertThat(response.getBody().getTitle()).isEqualTo("1984");
        System.out.println("  ✅ Title matches: " + response.getBody().getTitle());
        
        System.out.println("→ Verifying Author field...");
        assertThat(response.getBody().getAuthor()).isEqualTo("George Orwell");
        System.out.println("  ✅ Author matches: " + response.getBody().getAuthor());
        
        System.out.println("→ Verifying Genre field...");
        assertThat(response.getBody().getGenre()).isEqualTo("Dystopian Fiction");
        System.out.println("  ✅ Genre matches: " + response.getBody().getGenre());
        
        System.out.println("\n🎉 Book created successfully:");
        System.out.println("  📌 ID: " + response.getBody().getId());
        System.out.println("  📖 Title: " + response.getBody().getTitle());
        System.out.println("  ✍️ Author: " + response.getBody().getAuthor());
        System.out.println("  🎭 Genre: " + response.getBody().getGenre());
        System.out.println("✅ TEST 2 PASSED\n");
    }

    // ================================================================
    // TODO: Add more tests below (you'll implement these)
    // ================================================================

    // Test #3: testGetBookById_Success
    @Test
    @DisplayName("Should retrieve a book by ID successfully")
    void testGetBookById_Success() {
        System.out.println("\n========================================");
        System.out.println("📚 TEST 3: Get Book by ID");
        System.out.println("========================================");
        
        // Arrange - create a book first
        Book newBook = new Book(null, "The Hobbit", "J.R.R. Tolkien", "Fantasy");
        System.out.println("📝 Creating book: " + newBook.getTitle());
        ResponseEntity<Book> createResponse = restTemplate.postForEntity("/api/books", newBook, Book.class);
        Long bookId = createResponse.getBody().getId();
        System.out.println("✅ Book created with ID: " + bookId);
        
        // Act - retrieve the book by ID
        System.out.println("\n🔍 Retrieving book by ID: " + bookId);
        ResponseEntity<Book> response = restTemplate.getForEntity("/api/books/" + bookId, Book.class);
        
        // Assert - verify the response
        System.out.println("\n🔍 Verifying response...");
        System.out.println("→ Checking status code...");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        System.out.println("  ✅ Status: " + response.getStatusCode());
        
        System.out.println("→ Checking response body exists...");
        assertThat(response.getBody()).isNotNull();
        System.out.println("  ✅ Response body is not null");
        
        System.out.println("→ Verifying ID matches...");
        assertThat(response.getBody().getId()).isEqualTo(bookId);
        System.out.println("  ✅ ID matches: " + response.getBody().getId());
        
        System.out.println("→ Verifying Title field...");
        assertThat(response.getBody().getTitle()).isEqualTo("The Hobbit");
        System.out.println("  ✅ Title matches: " + response.getBody().getTitle());
        
        System.out.println("→ Verifying Author field...");
        assertThat(response.getBody().getAuthor()).isEqualTo("J.R.R. Tolkien");
        System.out.println("  ✅ Author matches: " + response.getBody().getAuthor());
        
        System.out.println("→ Verifying Genre field...");
        assertThat(response.getBody().getGenre()).isEqualTo("Fantasy");
        System.out.println("  ✅ Genre matches: " + response.getBody().getGenre());
        
        System.out.println("\n🎉 Book retrieved successfully:");
        System.out.println("  📌 ID: " + response.getBody().getId());
        System.out.println("  📖 Title: " + response.getBody().getTitle());
        System.out.println("  ✍️ Author: " + response.getBody().getAuthor());
        System.out.println("  🎭 Genre: " + response.getBody().getGenre());
        System.out.println("✅ TEST 3 PASSED\n");
    }

    // Test #4: testGetBookById_NotFound (404)
    // Test #5: testUpdateBook_Success
    // Test #6: testDeleteBook_Success
    // Test #7: testCreateBook_MissingTitle (400)
    // Test #8: testCreateBook_MissingGenre (400)
    // Test #9: testCreateBook_GenreTooLong (400)

}
