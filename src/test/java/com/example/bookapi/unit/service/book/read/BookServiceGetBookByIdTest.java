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

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

/**
 * Unit tests for BookService.getBookById().
 *
 * This test verifies:
 * - The service returns the correct book for a valid ID.
 * - The service throws ResourceNotFoundException for a missing ID.
 */
public class BookServiceGetBookByIdTest {
    @Mock
    private BookRepository bookRepository;
    @InjectMocks
    private BookService bookService;
    @BeforeEach
    void setUp() { MockitoAnnotations.openMocks(this); }

    @Test
    @DisplayName("Should return book when ID exists")
    void testGetBookById_Success() {
        Book book = new Book(); book.setId(1L); book.setTitle("Effective Java");
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        Book found = bookService.getBookById(1L);
        assertThat(found).isNotNull();
        assertThat(found.getId()).isEqualTo(1L);
        assertThat(found.getTitle()).isEqualTo("Effective Java");
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when ID does not exist")
    void testGetBookById_NotFound() {
        when(bookRepository.findById(999L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> bookService.getBookById(999L));
        verify(bookRepository, times(1)).findById(999L);
    }
}
