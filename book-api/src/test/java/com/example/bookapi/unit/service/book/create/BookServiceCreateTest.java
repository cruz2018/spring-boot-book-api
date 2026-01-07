/**
 * This test class validates the 'create' operation of the BookService.
 * It ensures that when a new Book is provided, the service correctly delegates
 * to the BookRepository to persist the book, and returns the saved entity with
 * the expected properties (including the generated ID).
 *
 * The main test verifies:
 * - The BookService calls the repository's save method with the correct Book.
 * - The returned Book has the expected ID, title, and author.
 * - The repository interaction occurs exactly once.
 */
package com.example.bookapi.unit.service.book.create;

import com.example.bookapi.Book;
import com.example.bookapi.BookRepository;
import com.example.bookapi.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public class BookServiceCreateTest {
    @Mock
    private BookRepository bookRepository;
    @InjectMocks
    private BookService bookService;
    @BeforeEach
    void setUp() { MockitoAnnotations.openMocks(this); }

    @Test
    @DisplayName("Should create a book using repository")
    void testCreateBook_Success() {
        // Create a new Book object and set its title and author
        Book book = new Book();
        book.setTitle("Clean Code");
        book.setAuthor("Robert Martin");

        // Prepare a Book object representing what the repository should return after saving (with an ID assigned)
        Book savedBook = new Book();
        savedBook.setId(1L);
        savedBook.setTitle("Clean Code");
        savedBook.setAuthor("Robert Martin");

        // Mock the repository: when save is called with the book, it returns savedBook
        when(bookRepository.save(book)).thenReturn(savedBook);

        // Call the method under test: BookService.createBook(book)
        Book created = bookService.createBook(book);

        // Assert that the returned book has the expected ID, title, and author
        assertThat(created.getId()).isEqualTo(1L);
        assertThat(created.getTitle()).isEqualTo("Clean Code");
        assertThat(created.getAuthor()).isEqualTo("Robert Martin");

        // Verify that the repository’s save method was called exactly once with the correct book
        verify(bookRepository, times(1)).save(book);
    }

    /**
     * This test verifies that when multiple books are created, each receives the correct (mocked) sequential ID.
     * It also checks that the repository's save method is called exactly once for each book.
     */
    @Test
    @DisplayName("Should generate sequential IDs for multiple books (mocked)")
    void testCreateBook_GeneratesSequentialIds() {
        // Create three new Book objects, each with a unique title
        Book book1 = new Book(); book1.setTitle("Book 1");
        Book book2 = new Book(); book2.setTitle("Book 2");
        Book book3 = new Book(); book3.setTitle("Book 3");

        // Prepare three Book objects representing what the repository should return after saving
        // Each has a unique ID and matching title
        Book saved1 = new Book(); saved1.setId(1L); saved1.setTitle("Book 1");
        Book saved2 = new Book(); saved2.setId(2L); saved2.setTitle("Book 2");
        Book saved3 = new Book(); saved3.setId(3L); saved3.setTitle("Book 3");

        // Mock the repository: when save is called with book1, book2, or book3, it returns the corresponding saved Book
        when(bookRepository.save(book1)).thenReturn(saved1);
        when(bookRepository.save(book2)).thenReturn(saved2);
        when(bookRepository.save(book3)).thenReturn(saved3);

        // Call the service method to create each book, capturing the returned Book objects
        Book created1 = bookService.createBook(book1);
        Book created2 = bookService.createBook(book2);
        Book created3 = bookService.createBook(book3);

        // Assert that each created Book has the expected sequential ID
        assertThat(created1.getId()).isEqualTo(1L);
        assertThat(created2.getId()).isEqualTo(2L);
        assertThat(created3.getId()).isEqualTo(3L);

        // Verify that the repository’s save method was called exactly once for each book
        verify(bookRepository, times(1)).save(book1);
        verify(bookRepository, times(1)).save(book2);
        verify(bookRepository, times(1)).save(book3);
    }
}