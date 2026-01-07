// Package for delete operation unit tests
package com.example.bookapi.unit.service.book.delete;

// Import JUnit lifecycle and test utilities
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
// Import Mockito for mocking dependencies
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
// Import Book entity, repository, and service
import com.example.bookapi.BookRepository;
import com.example.bookapi.BookService;
import com.example.bookapi.exception.ResourceNotFoundException;
// Import assertion and mocking static methods
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/**
 * Unit tests for BookService.deleteBook().
 *
 * This test verifies:
 * - The service deletes an existing book when the ID exists.
 * - The service throws ResourceNotFoundException when the ID does not exist.
 * - The repository's deleteById is only called for existing IDs.
 */
public class BookServiceDeleteTest {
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

    // Test: Successful delete when book ID exists
    @Test
    @DisplayName("Should delete book when ID exists")
    void testDeleteBook_Success() {
        Long existingBookId = 1L; // TECHNICAL: Simulates a valid book ID that exists in the database
        // TECHNICAL: Mock repository to simulate that the book exists (returns true)
        when(bookRepository.existsById(existingBookId)).thenReturn(true);
        // TECHNICAL: Call the service method under test, which should check existence and then delete
        bookService.deleteBook(existingBookId);
        // TECHNICAL: Verify that existsById was checked and deleteById was called exactly once
        verify(bookRepository, times(1)).existsById(existingBookId);
        verify(bookRepository, times(1)).deleteById(existingBookId);
    }

    // Test: Exception thrown when book ID does not exist
    @Test
    @DisplayName("Should throw ResourceNotFoundException when ID does not exist")
    void testDeleteBook_NotFound() {
        Long nonExistentBookId = 999L; // TECHNICAL: Simulates an invalid book ID that does not exist in the database
        // TECHNICAL: Mock repository to simulate that the book does not exist (returns false)
        when(bookRepository.existsById(nonExistentBookId)).thenReturn(false);
        // TECHNICAL: Assert that the service throws ResourceNotFoundException when trying to delete a non-existent book
        assertThrows(ResourceNotFoundException.class, () -> bookService.deleteBook(nonExistentBookId));
        // TECHNICAL: Verify that existsById was checked, but deleteById was never called
        verify(bookRepository, times(1)).existsById(nonExistentBookId);
        verify(bookRepository, never()).deleteById(any(Long.class));
    }
}
