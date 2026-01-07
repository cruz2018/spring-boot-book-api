# BOOK-101: Add H2 Database Integration

## 📋 Task Information

**Type**: Story  
**Priority**: High  
**Epic**: Database Layer  
**Sprint**: Sprint 1  
**Story Points**: 5  
**Assignee**: Backend Developer  
**Reporter**: Tech Lead  

---

## 📝 Description

Replace the in-memory HashMap storage with H2 database to implement proper data persistence and learn database integration patterns.

**Current State**: BookService uses HashMap for storage (data lost on restart)  
**Desired State**: BookService uses H2 database with JPA (data persisted)

---

## 🎯 Acceptance Criteria

- [ ] H2 database dependency added to pom.xml
- [ ] Spring Data JPA dependency added to pom.xml
- [ ] application.properties configured with H2 settings
- [ ] Book entity annotated with @Entity, @Table, @Id
- [ ] BookRepository interface created extending JpaRepository
- [ ] BookService refactored to use BookRepository
- [ ] HashMap and AtomicLong removed from BookService
- [ ] All existing tests pass with database
- [ ] H2 console accessible at /h2-console
- [ ] Application runs successfully with database

---

## 🔧 Technical Details

### Dependencies Required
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

### Files to Modify
1. **pom.xml** - Add dependencies
2. **application.properties** - Add database configuration
3. **Book.java** - Add JPA annotations
4. **BookRepository.java** - Create new interface
5. **BookService.java** - Refactor to use repository

### Configuration
```properties
spring.datasource.url=jdbc:h2:mem:bookdb
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.hibernate.ddl-auto=create-drop
spring.h2.console.enabled=true
```

---

## 📚 Implementation Steps

### Step 1: Add Dependencies (10 min)
- Open pom.xml
- Add H2 database dependency
- Add Spring Data JPA dependency
- Run `mvn clean install`

### Step 2: Configure Database (10 min)
- Create/update application.properties
- Add H2 datasource configuration
- Add JPA configuration
- Enable H2 console

### Step 3: Update Book Entity (15 min)
- Add @Entity annotation
- Add @Table(name = "books")
- Add @Id to id field
- Add @GeneratedValue(strategy = GenerationType.IDENTITY)
- Add @Column annotations

### Step 4: Create Repository (10 min)
- Create BookRepository interface
- Extend JpaRepository<Book, Long>
- Add @Repository annotation
- No methods needed (JPA provides CRUD automatically)

### Step 5: Refactor BookService (30 min)
- Remove HashMap and AtomicLong
- Inject BookRepository with @Autowired
- Replace HashMap operations with repository methods
- Update createBook() to use repository.save()
- Update getAllBooks() to use repository.findAll()
- Update getBookById() to use repository.findById()
- Update updateBook() to use repository.save()
- Update deleteBook() to use repository.deleteById()

### Step 6: Run Tests (20 min)
- Run all unit tests
- Run all integration tests
- Fix any failing tests
- Verify data persistence

### Step 7: Verification (15 min)
- Start application
- Access H2 console (http://localhost:8080/h2-console)
- Create books via API
- Verify data in H2 console
- Test CRUD operations

---

## ✅ Definition of Done

- [ ] Code implemented and committed
- [ ] All tests passing (unit + integration)
- [ ] Code reviewed by peer
- [ ] Documentation updated
- [ ] H2 console accessible and working
- [ ] No compiler warnings
- [ ] Application runs without errors
- [ ] Data persists correctly in database

---

## 🧪 Testing Strategy

### Unit Tests
- All existing unit tests must pass
- Tests now interact with in-memory H2
- Use @DataJpaTest for repository tests

### Integration Tests
- All existing integration tests must pass
- Database cleaned between tests
- Test data isolation

### Manual Testing
1. Start application
2. Open H2 console
3. Create book via POST /api/books
4. Verify in database SELECT * FROM books
5. Restart application
6. Verify data persists (if using file-based H2)

---

## 📊 Effort Breakdown

| Activity | Estimated Time |
|----------|----------------|
| Add dependencies | 10 min |
| Configure database | 10 min |
| Update Book entity | 15 min |
| Create repository | 10 min |
| Refactor service | 30 min |
| Run/fix tests | 20 min |
| Verification | 15 min |
| **Total** | **110 min (~2 hours)** |

---

## 🔗 Related Tasks

- **Blocked By**: None
- **Blocks**: BOOK-104 (PostgreSQL Integration)
- **Related**: BOOK-102 (Validation), BOOK-103 (Exception Handling)

---

## 📖 Learning Resources

- [Spring Data JPA Guide](https://spring.io/guides/gs/accessing-data-jpa/)
- [H2 Database Documentation](https://www.h2database.com/html/main.html)
- [JPA Annotations Reference](https://docs.oracle.com/javaee/7/api/javax/persistence/package-summary.html)

---

## 💡 Notes

- H2 is in-memory by default (data lost on restart)
- Can configure file-based H2 for persistence
- Later migrate to PostgreSQL for production
- Keep existing test structure

---

**Created**: December 24, 2025  
**Last Updated**: December 24, 2025  
**Status**: To Do
