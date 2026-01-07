package com.example.bookapi;
import com.example.bookapi.exception.ResourceNotFoundException; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Service layer for managing books.
 *
 * TECHNICAL EXPLANATION (for maintainers and testers):
 *
 * - This class exposes the public API for all book-related business logic.
 * - Each public method should be covered by dedicated unit tests to ensure correct behavior and robust error handling.
 * - Unit tests should mock BookRepository to isolate service logic from database concerns.
 * - Exception handling is implemented to provide clear error feedback for missing resources.
 *
 * EVOLUTION:
 * ❌ v1: HashMap + AtomicLong (in-memory, data lost on restart)
 * ✅ v2: BookRepository + H2 Database (data persisted)
 * ✅ v3: Exception handling (throws ResourceNotFoundException instead of returning Optional.empty())
 *
 * KEY FEATURES:
 * - Database persistence with JPA
 * - Automatic ID generation
 * - Custom exception handling for missing resources
 * - Clean API without Optional returns
 *
 * UNIT TESTING BEST PRACTICES:
 * - Test each public method (getAllBooks, getBookById, createBook, updateBook, deleteBook) in isolation.
 * - Cover both normal and error scenarios (e.g., not found, invalid input).
 * - Use Mockito to mock BookRepository interactions.
 * - Validate that exceptions are thrown as expected for error cases.
 */
@Service
public class BookService {
    
    // ❌ OLD CODE (deleted):
    // private final Map<Long, Book> books = new HashMap<>();
    // private final AtomicLong idCounter = new AtomicLong();
    
    // ✅ NEW CODE: Inject BookRepository
    @Autowired  // Spring injects BookRepository automatically
    private BookRepository bookRepository;
    
    /**
     * Get all books from database.
     *
     * UNIT TESTING:
     * - Test should verify that bookRepository.findAll() is called and the returned list matches expectations.
     * - No error scenario for this method (always returns a list, possibly empty).
     */
    public List<Book> getAllBooks() {
        return bookRepository.findAll();  // JPA: SELECT * FROM books
    }

    /**
     * Get book by ID from database.
     *
     * UNIT TESTING:
     * - Test should verify correct book is returned for a valid ID.
     * - Test should verify ResourceNotFoundException is thrown for a missing ID.
     *
     * EVOLUTION:
     * v1: books.get(id) → returned null if not found
     * v2: bookRepository.findById(id) → returned Optional.empty() if not found
     * v3: .orElseThrow() → throws ResourceNotFoundException if not found
     *
     * @param id The book ID
     * @return Book object if found
     * @throws ResourceNotFoundException if book with given ID doesn't exist
     */
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }    

    /**
     * Create new book in database.
     *
     * UNIT TESTING:
     * - Test should verify that bookRepository.save(book) is called and the returned book has an ID.
     * - Test edge cases such as null or invalid book data if applicable (validation may be handled elsewhere).
     *
     * BEFORE:
     * 1. idCounter.incrementAndGet()
     * 2. book.setId(id)
     * 3. books.put(id, book)
     *
     * NOW:
     * - bookRepository.save(book)
     * - Database auto-generates ID
     * - @GeneratedValue does the work!
     */
    public Book createBook(Book book) {
        return bookRepository.save(book);  // JPA: INSERT INTO books (...) VALUES (...)
    }

    /**
     * Update existing book in database.
     *
     * UNIT TESTING:
     * - Test should verify that bookRepository.existsById(id) is checked.
     * - Test should verify that bookRepository.save(book) is called with the correct ID.
     * - Test should verify ResourceNotFoundException is thrown if the book does not exist.
     *
     * EVOLUTION:
     * v1: books.put(id, book) → silent failure if ID didn't exist
     * v2: Check existsById(), return Optional.empty() if not found
     * v3: Throw ResourceNotFoundException if not found
     *
     * @param id The book ID to update
     * @param book The updated book data
     * @return Updated book object
     * @throws ResourceNotFoundException if book with given ID doesn't exist
     */
    public Book updateBook(Long id, Book book) {
        if (!bookRepository.existsById(id)) {  // JPA: SELECT COUNT(*) FROM books WHERE id = ?
            throw new ResourceNotFoundException("Book not found with id: " + id);
        }
        book.setId(id);  // Ensure ID is set
        return bookRepository.save(book);  // JPA: UPDATE books SET ... WHERE id = ?
    }

    /**
     * Delete book from database.
     *
     * UNIT TESTING:
     * - Test should verify that bookRepository.existsById(id) is checked.
     * - Test should verify that bookRepository.deleteById(id) is called for existing IDs.
     * - Test should verify ResourceNotFoundException is thrown if the book does not exist.
     *
     * EVOLUTION:
     * v1: books.remove(id) → returned null if not found
     * v2: Check existsById(), return false if not found
     * v3: Throw ResourceNotFoundException if not found
     *
     * @param id The book ID to delete
     * @throws ResourceNotFoundException if book with given ID doesn't exist
     */
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {  // Check if exists
            throw new ResourceNotFoundException("Book not found with id: " + id);
        }
        bookRepository.deleteById(id);  // JPA: DELETE FROM books WHERE id = ?
    }
}
