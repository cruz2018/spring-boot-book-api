package com.example.bookapi.unit.service.book.read;

import com.example.bookapi.Book;
import com.example.bookapi.BookRepository;
import com.example.bookapi.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

/**
 * Unit tests for BookService.getAllBooks().
 *
 * This test verifies:
 * - The service calls bookRepository.findAll().
 * - The returned list matches the repository's result.
 * - The method works for both non-empty and empty lists.
 */
public class BookServiceGetAllBooksTest {
    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @BeforeEach
    void setUp() { MockitoAnnotations.openMocks(this); }

    /**
     * TIP: For full test output, check target/surefire-reports/BookServiceGetAllBooksTest.txt after running Maven.
     */

    @Test
    @DisplayName("Should return all books from repository")
    void testGetAllBooks_ReturnsBooks(org.junit.jupiter.api.TestInfo testInfo) {
        System.out.println("\n==============================");
        System.out.println("TEST: " + testInfo.getDisplayName());
        System.out.println("------------------------------");
        // Arrange: Prepare a list of books
        Book book1 = new Book(); book1.setId(1L); book1.setTitle("Book 1");
        Book book2 = new Book(); book2.setId(2L); book2.setTitle("Book 2");
        List<Book> books = Arrays.asList(book1, book2);
        System.out.println("Arrange: Mocked books: " + books);
        when(bookRepository.findAll()).thenReturn(books);

        // Act: Call the service method
        List<Book> result = bookService.getAllBooks();
        System.out.println("Act: Service returned: " + result);

        // Assert: The result matches the mocked list
        boolean sizeMatch = result.size() == 2;
        boolean contentMatch = result.containsAll(books);
        System.out.println("Assert: Size match? " + sizeMatch);
        System.out.println("Assert: Content match? " + contentMatch);
        assertThat(result).hasSize(2);
        assertThat(result).containsExactly(book1, book2);
        verify(bookRepository, times(1)).findAll();
        System.out.println("Result: PASSED - getAllBooks returns all books.");
        System.out.println("==============================\n");
    }

    @Test
    @DisplayName("Should return empty list when no books exist")
    void testGetAllBooks_ReturnsEmptyList(org.junit.jupiter.api.TestInfo testInfo) {
        System.out.println("\n==============================");
        System.out.println("TEST: " + testInfo.getDisplayName());
        System.out.println("------------------------------");
        // Arrange: Mock repository to return empty list
        when(bookRepository.findAll()).thenReturn(Collections.emptyList());
        System.out.println("Arrange: Mocked books: []");

        // Act: Call the service method
        List<Book> result = bookService.getAllBooks();
        System.out.println("Act: Service returned: " + result);

        // Assert: The result is an empty list
        boolean isEmpty = result.isEmpty();
        System.out.println("Assert: Is empty? " + isEmpty);
        assertThat(result).isEmpty();
        verify(bookRepository, times(1)).findAll();
        System.out.println("Result: PASSED - getAllBooks returns empty list when no books exist.");
        System.out.println("==============================\n");
    }
}
