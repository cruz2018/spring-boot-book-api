package com.example.bookapi;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Book entity database operations.
 * 
 * WHAT IS A REPOSITORY?
 * - Provides CRUD operations automatically (no code needed!)
 * - JpaRepository<Book, Long> means:
 *   - Book = Entity type
 *   - Long = ID type
 * 
 * AUTOMATIC METHODS PROVIDED (no implementation needed!):
 * - save(Book book) - CREATE or UPDATE
 * - findById(Long id) - READ by ID → returns Optional<Book>
 * - findAll() - READ all → returns List<Book>
 * - deleteById(Long id) - DELETE by ID
 * - existsById(Long id) - CHECK if exists → returns boolean
 * - count() - COUNT all books → returns long
 * 
 * HOW IT WORKS:
 * Spring Data JPA generates the implementation automatically!
 * You just declare the interface - Spring creates the class.
 * 
 * REPLACES:
 * - HashMap<Long, Book> books
 * - AtomicLong idCounter
 * - All manual CRUD logic
 */
@Repository  // Spring: This is a database repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
    // NO METHODS NEEDED!
    // JpaRepository provides everything:
    // - save(), findById(), findAll(), deleteById(), etc.
    
    // You CAN add custom queries later:
    // Example: List<Book> findByAuthor(String author);
    // Example: List<Book> findByGenre(String genre);
    // Spring generates SQL automatically!
}
