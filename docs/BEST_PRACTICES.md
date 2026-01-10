# 🎓 Spring Boot Best Practices

This document outlines the industry best practices demonstrated in this project.

---

## 1. Project Structure

### ✅ Layered Architecture

```
Presentation Layer (Controller)
         ↓
Business Logic Layer (Service)
         ↓
Data Access Layer (Repository)
         ↓
Database Layer
```

**Why?**
- Clear separation of concerns
- Easy to maintain and test
- Follows Single Responsibility Principle

**Example:**
```java
@RestController  // Presentation Layer
public class BookController {
    private final BookService bookService;  // Delegates to service
}

@Service  // Business Logic Layer
public class BookService {
    private final BookRepository bookRepository;  // Delegates to repository
}

@Repository  // Data Access Layer (auto-implemented by Spring Data)
public interface BookRepository extends JpaRepository<Book, Long> {}
```

---

## 2. Dependency Injection

### ✅ Constructor Injection (Recommended)

```java
@Service
public class BookService {
    private final BookRepository bookRepository;  // final = immutable
    
    // Constructor injection - Spring automatically injects
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
}
```

**Why Constructor > Field Injection?**
- ✅ Immutability with `final` keyword
- ✅ Easier to test (can inject mocks)
- ✅ Makes dependencies explicit
- ✅ Prevents circular dependencies

**❌ Avoid:**
```java
@Autowired  // Field injection - harder to test
private BookRepository bookRepository;
```

---

## 3. Exception Handling

### ✅ Global Exception Handler

```java
@ControllerAdvice  // Handles exceptions globally
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
        ResourceNotFoundException ex, WebRequest request) {
        
        ErrorResponse error = new ErrorResponse(
            HttpStatus.NOT_FOUND.value(),
            "Not Found",
            ex.getMessage(),
            request.getDescription(false).replace("uri=", "")
        );
        
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}
```

**Benefits:**
- Centralized error handling
- Consistent error responses
- Clean controller code
- Easy to add new exception types

---

## 4. RESTful API Design

### ✅ HTTP Method Usage

| Operation | HTTP Method | URL | Status Code |
|-----------|-------------|-----|-------------|
| Create | POST | `/api/books` | 201 Created |
| Read All | GET | `/api/books` | 200 OK |
| Read One | GET | `/api/books/{id}` | 200 OK / 404 Not Found |
| Update | PUT | `/api/books/{id}` | 200 OK / 404 Not Found |
| Delete | DELETE | `/api/books/{id}` | 204 No Content / 404 Not Found |

### ✅ Resource Naming
- Use **plural nouns**: `/books` not `/book`
- Use **lowercase**: `/books` not `/Books`
- Use **hyphens** for multi-word: `/book-categories`

### ✅ Response Status Codes
```java
@PostMapping
public ResponseEntity<Book> createBook(@RequestBody Book book) {
    Book saved = bookService.createBook(book);
    return new ResponseEntity<>(saved, HttpStatus.CREATED);  // 201
}

@GetMapping("/{id}")
public ResponseEntity<Book> getBookById(@PathVariable Long id) {
    Book book = bookService.getBookById(id);  // throws 404 if not found
    return ResponseEntity.ok(book);  // 200
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
    bookService.deleteBook(id);
    return ResponseEntity.noContent().build();  // 204
}
```

---

## 5. Validation

### ✅ Bean Validation Annotations

```java
@Entity
public class Book {
    
    @NotBlank(message = "Title is required")
    @Size(min = 1, max = 255, message = "Title must be between 1 and 255 characters")
    private String title;
    
    @NotBlank(message = "Author is required")
    private String author;
    
    @Pattern(regexp = "^(?:ISBN(?:-1[03])?:? )?(?=[0-9X]{10}$|(?=(?:[0-9]+[- ]){3})[- 0-9X]{13}$|97[89][0-9]{10}$|(?=(?:[0-9]+[- ]){4})[- 0-9]{17}$)(?:97[89][- ]?)?[0-9]{1,5}[- ]?[0-9]+[- ]?[0-9]+[- ]?[0-9X]$",
             message = "Invalid ISBN format")
    private String isbn;
    
    @Min(value = 1000, message = "Published year must be at least 1000")
    @Max(value = 2100, message = "Published year must be at most 2100")
    private Integer publishedYear;
}
```

**Enable in Controller:**
```java
@PostMapping
public ResponseEntity<Book> createBook(@Valid @RequestBody Book book) {
    //                                  ^^^^^ activates validation
}
```

---

## 6. Testing Best Practices

### ✅ Test Pyramid

```
       /\
      /E2E\      <- Few (3-5 tests)
     /------\
    /Integra \   <- Some (10-15 tests)
   /----------\
  /Unit Tests  \  <- Many (80% of tests)
 /--------------\
```

### ✅ Unit Test Structure (AAA Pattern)

```java
@Test
@DisplayName("Should return book when ID exists")
void testGetBookById_Success() {
    // ARRANGE - Set up test data and mocks
    Book book = new Book();
    book.setId(1L);
    book.setTitle("Effective Java");
    when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
    
    // ACT - Execute the method under test
    Book found = bookService.getBookById(1L);
    
    // ASSERT - Verify the results
    assertThat(found).isNotNull();
    assertThat(found.getId()).isEqualTo(1L);
    assertThat(found.getTitle()).isEqualTo("Effective Java");
    
    // VERIFY - Check mock interactions
    verify(bookRepository, times(1)).findById(1L);
}
```

### ✅ Test Naming Convention

```
test[MethodName]_[Scenario]

Examples:
- testGetBookById_Success
- testGetBookById_NotFound
- testCreateBook_Success
- testCreateBook_WithInvalidData
```

### ✅ Use Mocks for Unit Tests

```java
@Mock  // Mock the dependency
private BookRepository bookRepository;

@InjectMocks  // Inject mocks into the class under test
private BookService bookService;

@BeforeEach
void setUp() {
    MockitoAnnotations.openMocks(this);  // Initialize mocks
}
```

---

## 7. Code Quality

### ✅ Use Lombok to Reduce Boilerplate

```java
@Data  // Generates getters, setters, toString, equals, hashCode
@NoArgsConstructor  // Generates no-args constructor
@AllArgsConstructor  // Generates all-args constructor
@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
}
```

### ✅ Meaningful Variable Names

```java
// ❌ Bad
Book b = new Book();
List<Book> bs = service.getAll();

// ✅ Good
Book book = new Book();
List<Book> books = bookService.getAllBooks();
```

### ✅ Single Responsibility Principle

```java
// ❌ Bad - Service doing too much
@Service
public class BookService {
    public Book createBook(Book book) {
        // Validate book
        // Save to database
        // Send email notification
        // Log activity
        // Update cache
    }
}

// ✅ Good - Each class has one responsibility
@Service
public class BookService {
    private final BookRepository repository;
    private final BookValidator validator;
    private final EmailService emailService;
    
    public Book createBook(Book book) {
        validator.validate(book);
        Book saved = repository.save(book);
        emailService.sendNotification(saved);
        return saved;
    }
}
```

---

## 8. Configuration Management

### ✅ Use application.properties

```properties
# Server Configuration
server.port=8080

# Database Configuration
spring.datasource.url=jdbc:h2:file:./data/bookdb
spring.datasource.username=sa
spring.datasource.password=password

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

### ✅ Use Profiles for Different Environments

```properties
# application-dev.properties
spring.jpa.show-sql=true
logging.level.org.springframework=DEBUG

# application-prod.properties
spring.jpa.show-sql=false
logging.level.org.springframework=WARN
```

Run with profile:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

---

## 9. Documentation

### ✅ JavaDoc Comments

```java
/**
 * Service class for managing Book entities.
 * Provides CRUD operations and business logic for books.
 *
 * @author Marcus Ferreira
 * @version 1.0
 * @since 2026-01-07
 */
@Service
public class BookService {
    
    /**
     * Retrieves a book by its ID.
     *
     * @param id the ID of the book to retrieve
     * @return the Book entity
     * @throws ResourceNotFoundException if book with given ID does not exist
     */
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }
}
```

### ✅ README.md

Every project should have:
- Project description
- Installation instructions
- API endpoints
- Testing instructions
- Contributing guidelines

---

## 10. Git Best Practices

### ✅ Commit Message Convention

```
<type>(<scope>): <subject>

Examples:
feat(service): add book creation logic
fix(controller): handle null pointer in getBookById
test(service): add unit tests for updateBook
docs(readme): update installation instructions
refactor(model): simplify Book entity structure
```

### ✅ .gitignore

```gitignore
# Build artifacts
target/
*.jar
*.war

# IDE files
.idea/
*.iml
.vscode/

# Database files
*.db
*.trace.db

# OS files
.DS_Store
Thumbs.db
```

---

## Summary Checklist

- [ ] Layered architecture (Controller → Service → Repository)
- [ ] Constructor injection over field injection
- [ ] Global exception handler
- [ ] RESTful API design (correct HTTP methods & status codes)
- [ ] Bean validation annotations
- [ ] Comprehensive unit tests (>80% coverage)
- [ ] Integration tests for endpoints
- [ ] Lombok for boilerplate reduction
- [ ] Meaningful names and comments
- [ ] application.properties configuration
- [ ] JavaDoc documentation
- [ ] README.md with instructions
- [ ] .gitignore for build artifacts

---

**Next:** Explore [Common Patterns](COMMON_PATTERNS.md) →
