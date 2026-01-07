# Task 1.1: Add Database (H2)

## 🎯 Goal
Replace HashMap with H2 in-memory database to learn real database integration.

## 📚 What You'll Learn
- JPA (Java Persistence API)
- Hibernate ORM
- @Entity annotation
- @Repository pattern
- Database relationships

## 🔧 Implementation Steps

### Step 1: Add H2 Dependency
Add to `pom.xml`:
```xml
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
```

### Step 2: Configure Database
Add to `application.properties`:
```properties
# H2 Database Configuration
spring.datasource.url=jdbc:h2:mem:bookdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true

# H2 Console (for debugging)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

### Step 3: Update Book Entity
Modify `Book.java`:
```java
import jakarta.persistence.*;

@Entity  // Marks this as a database table
@Table(name = "books")  // Table name
public class Book {
    
    @Id  // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-increment
    private Long id;
    
    @Column(nullable = false)  // NOT NULL constraint
    private String title;
    
    @Column(nullable = false)
    private String author;
    
    private String genre;
    
    // Constructor, getters, setters...
}
```

### Step 4: Create Repository
Create `BookRepository.java`:
```java
package com.example.bookapi;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // Spring Data JPA provides CRUD methods automatically:
    // - save()
    // - findById()
    // - findAll()
    // - deleteById()
    // - etc.
}
```

### Step 5: Update BookService
Modify `BookService.java`:
```java
@Service
public class BookService {
    
    @Autowired  // Inject repository
    private BookRepository bookRepository;
    
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }
    
    public Book createBook(Book book) {
        return bookRepository.save(book);
    }
    
    public Optional<Book> updateBook(Long id, Book book) {
        if (!bookRepository.existsById(id)) {
            return Optional.empty();
        }
        book.setId(id);
        return Optional.of(bookRepository.save(book));
    }
    
    public boolean deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            return false;
        }
        bookRepository.deleteById(id);
        return true;
    }
}
```

## ✅ Verification
1. Run application: `mvn spring-boot:run`
2. Access H2 console: http://localhost:8080/h2-console
3. Test endpoints with Postman/curl
4. Run tests: `mvn test`

## 🎓 Key Concepts

### @Entity
- Marks class as database table
- Each instance = one row

### @Id & @GeneratedValue
- @Id = Primary key
- @GeneratedValue = Auto-increment (1, 2, 3...)

### JpaRepository
- Provides CRUD methods automatically
- No need to write SQL!
- Spring generates queries for you

## 📝 Notes
- HashMap is deleted - all data in database now
- Tests need to be updated (@DataJpaTest)
- H2 is in-memory - data lost when app stops
- Later: Replace with PostgreSQL/MySQL for production

## ⏱️ Estimated Time
2-3 hours

## 📖 Resources
- [Spring Data JPA Guide](https://spring.io/guides/gs/accessing-data-jpa/)
- [H2 Database Documentation](https://www.h2database.com/)
