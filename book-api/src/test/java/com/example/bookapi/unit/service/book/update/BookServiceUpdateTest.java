
// Package for update operation unit tests
package com.example.bookapi.unit.service.book.update;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.TestInfo;


// Import Book entity, repository, and service
import com.example.bookapi.Book;
import com.example.bookapi.BookRepository;
import com.example.bookapi.BookService;
import com.example.bookapi.exception.ResourceNotFoundException;
// Import JUnit and Mockito utilities
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

// Import assertion and mocking static methods
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/**
 * Unit tests for BookService.updateBook().
 *
 * This test verifies:
 * - The service updates an existing book when the ID exists.
 * - The service throws ResourceNotFoundException when the ID does not exist.
 */
public class BookServiceUpdateTest {
        // Print a summary after each test for better output
        @AfterEach
        void afterEachTest(TestInfo testInfo) {
            System.out.println(">>> FINISHED: " + testInfo.getDisplayName() + " <<<\n");
        }
    // Mock the BookRepository dependency
    @Mock
    private BookRepository bookRepository;
    // Inject the mock into BookService
    @InjectMocks
    private BookService bookService;
    // Initialize mocks before each test
    @BeforeEach
    void setUp() { MockitoAnnotations.openMocks(this); }

    // Test: Successful update when book ID exists
    @Test
    @DisplayName("Should update book when ID exists")
    void testUpdateBook_Success() {
        Long existingBookId = 1L; // The ID of the book to update (simulates an existing book)
        // Create a Book object with the new title
        Book updatedBook = new Book(); updatedBook.setTitle("Updated Title");
        // Mock repository to say the book exists
        when(bookRepository.existsById(existingBookId)).thenReturn(true);
        // Mock repository to return the saved book with the correct ID
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> {
            Book bookToSave = invocation.getArgument(0); // Get the book passed to save()
            bookToSave.setId(existingBookId); // Set the ID as if the DB did it
            return bookToSave; // Return the updated book
        });
        // Call the service method under test
        Book result = bookService.updateBook(existingBookId, updatedBook);
        // Assert the returned book has the correct ID and title
        assertThat(result.getId()).isEqualTo(existingBookId);
        assertThat(result.getTitle()).isEqualTo("Updated Title");
        // Verify repository methods were called as expected
        verify(bookRepository, times(1)).existsById(existingBookId);
        verify(bookRepository, times(1)).save(updatedBook);
    }

    // Test: Exception thrown when book ID does not exist
    @Test
    @DisplayName("Should throw ResourceNotFoundException when ID does not exist")
    void testUpdateBook_NotFound() {
        Long id = 999L; // Non-existent ID
        // Create a Book object (content doesn't matter)
        Book updatedBook = new Book(); updatedBook.setTitle("Doesn't Matter");
        // Mock repository to say the book does not exist
        when(bookRepository.existsById(id)).thenReturn(false);
        // Assert that the service throws the expected exception
        assertThrows(ResourceNotFoundException.class, () -> bookService.updateBook(id, updatedBook));
        // Verify existsById was called, but save was never called
        verify(bookRepository, times(1)).existsById(id);
        verify(bookRepository, never()).save(any(Book.class));
    }
}
