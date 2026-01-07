package com.example.bookapi.unit.service.book.read;

import com.example.bookapi.Book;
import com.example.bookapi.BookRepository;
import com.example.bookapi.BookService;
import com.example.bookapi.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class BookServiceReadTest {
    @Mock
    private BookRepository bookRepository;
    @InjectMocks
    private BookService bookService;
    @BeforeEach
    void setUp() { MockitoAnnotations.openMocks(this); }

    @Test
    @DisplayName("Should return empty list when no books exist")
    void testGetAllBooks_EmptyList() {
        when(bookRepository.findAll()).thenReturn(Collections.emptyList());
        List<Book> books = bookService.getAllBooks();
        assertThat(books).isEmpty();
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return all books when books exist")
    void testGetAllBooks_WithBooks() {
        Book bookA = new Book(); bookA.setId(1L); bookA.setTitle("Book A");
        Book bookB = new Book(); bookB.setId(2L); bookB.setTitle("Book B");
        List<Book> booksList = Arrays.asList(bookA, bookB);
        when(bookRepository.findAll()).thenReturn(booksList);
        List<Book> books = bookService.getAllBooks();
        assertThat(books).hasSize(2);
        assertThat(books).extracting("title").containsExactlyInAnyOrder("Book A", "Book B");
        verify(bookRepository, times(1)).findAll();
    }

    // ...existing code for getAllBooks tests only...
}