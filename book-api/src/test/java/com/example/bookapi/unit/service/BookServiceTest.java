
/**
 * TECHNICAL EXPLANATION:
 *
 * This test class (BookServiceTest) is responsible for unit testing the public methods of the BookService class.
 *
 * - Each test method should focus on a single public method of BookService.
 * - The test 'shouldReturnAllBooks' only validates the behavior of getAllBooks().
 * - To fully cover BookService, you should add separate tests for:
 *     - getBookById(Long id)
 *     - createBook(Book book)
 *     - updateBook(Long id, Book book)
 *     - deleteBook(Long id)
 *
 * This approach ensures that each method is tested in isolation, covering both normal and error scenarios.
 *
 * You are correct: 'shouldReturnAllBooks' does NOT test the other methods. Each method needs its own dedicated test(s).
 */
package com.example.bookapi.unit.service;

import com.example.bookapi.Book;
import com.example.bookapi.BookRepository;
import com.example.bookapi.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookServiceTest {
    /**
     * TECHNICAL EXPLANATION:
     *
     * @Mock creates a mock instance of BookRepository. This allows us to simulate database operations
     * without requiring a real database, making the tests fast and isolated.
     */
    @Mock
    private BookRepository bookRepository;

    /**
     * @InjectMocks creates an instance of BookService and injects the mock BookRepository into it.
     * This ensures that when BookService methods are called in tests, they use the mocked repository.
     */
    @InjectMocks
    private BookService bookService;

    /**
     * @BeforeEach runs before each test method. MockitoAnnotations.openMocks(this) initializes
     * the @Mock and @InjectMocks annotations, setting up the test context for each test.
     */
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * UNIT TEST: getAllBooks()
     *
     * This test verifies that BookService.getAllBooks() correctly returns all books from the repository.
     *
     * TEST STRATEGY:
     * - Arrange: Prepare a mock list of books and configure the mock repository to return it.
     * - Act: Call the service method under test.
     * - Assert: Validate the returned list matches the mock data and that the repository method was called exactly once.
     *
     * This test does NOT cover other methods (e.g., getBookById, createBook, etc.).
     */
    @Test
    void shouldReturnAllBooks() {
        // Arrange: Create mock book data and set up repository behavior
        Book book1 = new Book();
        book1.setId(1L);
        book1.setTitle("Book 1");
        Book book2 = new Book();
        book2.setId(2L);
        book2.setTitle("Book 2");
        List<Book> books = Arrays.asList(book1, book2);
        when(bookRepository.findAll()).thenReturn(books);

        // Act: Call the service method
        List<Book> result = bookService.getAllBooks();

        // Assert: Check the result and verify repository interaction
        assertEquals(2, result.size(), "Should return 2 books");
        assertEquals("Book 1", result.get(0).getTitle(), "First book title should match");
        assertEquals("Book 2", result.get(1).getTitle(), "Second book title should match");
        verify(bookRepository, times(1)).findAll(); // Ensure repository method was called once
    }
}
