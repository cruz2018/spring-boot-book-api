package com.example.bookapi;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class BookControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testCreateAndGetBook() {
        Book book = new Book(null, "Test Book", "Author", "Fiction");
        ResponseEntity<Book> postResponse = restTemplate.postForEntity("/api/books", book, Book.class);
        assertThat(postResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        Book created = postResponse.getBody();
        assertThat(created).isNotNull();
        assertThat(created.getId()).isNotNull();
        assertThat(created.getTitle()).isEqualTo("Test Book");

        ResponseEntity<Book> getResponse = restTemplate.getForEntity("/api/books/" + created.getId(), Book.class);
        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(getResponse.getBody()).isNotNull();
        assertThat(getResponse.getBody().getTitle()).isEqualTo("Test Book");
    }



    // ================================================================
    // YOUR TASK: Add more tests to cover update, delete, and validation scenarios
    // ================================================================

    @Test
    @DisplayName("Should create a book and return with book data including genre")
    void testCreateBook_Success() {
        // Arrange create a new book with genre
        Book newBook = new Book(null, "1984", "George Orwell", "Dystopian Fiction");

        // Act send POST request to create the book
        ResponseEntity<Book> response = restTemplate.postForEntity("/api/books", newBook, Book.class);

        // Assert verify the response
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getId()).isNotNull();
        assertThat(response.getBody().getTitle()).isEqualTo("1984");
        assertThat(response.getBody().getAuthor()).isEqualTo("George Orwell");
        assertThat(response.getBody().getGenre()).isEqualTo("Dystopian Fiction");
        
    }
    
}
