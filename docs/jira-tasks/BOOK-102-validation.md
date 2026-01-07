# BOOK-102: Implement Data Validation

## 📋 Task Information

**Type**: Story  
**Priority**: High  
**Epic**: Data Quality  
**Sprint**: Sprint 1  
**Story Points**: 3  
**Assignee**: Backend Developer  
**Reporter**: Product Owner  

---

## 📝 Description

Implement comprehensive data validation to prevent invalid book data from entering the system. Use Bean Validation (JSR-303) with custom error messages and proper error responses.

**Current State**: No validation - accepts any data  
**Desired State**: Validates title, author, genre with clear error messages

---

## 🎯 Acceptance Criteria

- [ ] Title is required (not null, not blank)
- [ ] Title length between 1-200 characters
- [ ] Author is required (not null, not blank)
- [ ] Author length between 1-100 characters
- [ ] Genre is optional
- [ ] Genre max length 50 characters
- [ ] @Valid annotation works in controller
- [ ] Validation errors return HTTP 400
- [ ] Error response includes field-specific messages
- [ ] All validation tests pass

---

## 🔧 Technical Details

### Validation Rules

| Field | Rules | Error Message |
|-------|-------|---------------|
| title | @NotBlank, @Size(min=1, max=200) | "Title is required", "Title must be 1-200 chars" |
| author | @NotBlank, @Size(min=1, max=100) | "Author is required", "Author must be 1-100 chars" |
| genre | @Size(max=50) | "Genre must be less than 50 chars" |

### Files to Modify
1. **Book.java** - Add validation annotations
2. **GlobalExceptionHandler.java** - Create handler for validation errors
3. **BookController.java** - Verify @Valid is present
4. **pom.xml** - Verify spring-boot-starter-validation

---

## 📚 Implementation Steps

### Step 1: Verify Dependency (5 min)
- Check pom.xml for spring-boot-starter-validation
- Add if missing
- Run `mvn clean install`

### Step 2: Add Validation Annotations (15 min)
- Open Book.java
- Add `@NotBlank` to title
- Add `@Size(min=1, max=200)` to title
- Add `@NotBlank` to author
- Add `@Size(min=1, max=100)` to author
- Add `@Size(max=50)` to genre
- Add custom error messages to each annotation

### Step 3: Create Exception Handler (30 min)
- Create GlobalExceptionHandler.java
- Add @ControllerAdvice annotation
- Create handleValidationErrors method
- Annotate with @ExceptionHandler(MethodArgumentNotValidException.class)
- Extract field errors from exception
- Build error response with timestamp, status, errors map
- Return ResponseEntity with HTTP 400

### Step 4: Verify Controller (5 min)
- Check BookController has @Valid on createBook
- Check BookController has @Valid on updateBook
- Add if missing

### Step 5: Write Tests (30 min)
- testCreateBook_MissingTitle → 400
- testCreateBook_TitleTooLong → 400
- testCreateBook_MissingAuthor → 400
- testCreateBook_GenreTooLong → 400
- Verify error response format

### Step 6: Manual Testing (15 min)
- Test with curl/Postman
- Verify error messages
- Test all validation rules

---

## ✅ Definition of Done

- [ ] Validation annotations added to Book
- [ ] GlobalExceptionHandler created
- [ ] Validation tests written and passing
- [ ] Manual testing completed
- [ ] Error responses are clear and helpful
- [ ] Documentation updated
- [ ] Code reviewed
- [ ] No compiler warnings

---

## 🧪 Testing Strategy

### Test Cases

**Test 1: Missing Title**
```json
POST /api/books
{
  "author": "Test Author",
  "genre": "Fiction"
}
Expected: 400 with error "Title is required"
```

**Test 2: Title Too Long**
```json
POST /api/books
{
  "title": "A".repeat(201),
  "author": "Author",
  "genre": "Fiction"
}
Expected: 400 with error "Title must be between 1 and 200 characters"
```

**Test 3: Missing Author**
```json
POST /api/books
{
  "title": "Book Title",
  "genre": "Fiction"
}
Expected: 400 with error "Author is required"
```

**Test 4: Genre Too Long**
```json
POST /api/books
{
  "title": "Title",
  "author": "Author",
  "genre": "A".repeat(51)
}
Expected: 400 with error "Genre must be less than 50 characters"
```

---

## 📊 Error Response Format

```json
{
  "timestamp": "2025-12-24T10:30:00",
  "status": 400,
  "errors": {
    "title": "Title is required",
    "author": "Author must be between 1 and 100 characters"
  }
}
```

---

## 📊 Effort Breakdown

| Activity | Estimated Time |
|----------|----------------|
| Verify dependency | 5 min |
| Add annotations | 15 min |
| Create exception handler | 30 min |
| Verify controller | 5 min |
| Write tests | 30 min |
| Manual testing | 15 min |
| **Total** | **100 min (~1.5 hours)** |

---

## 🔗 Related Tasks

- **Blocked By**: None
- **Blocks**: BOOK-103 (Exception Handling)
- **Related**: BOOK-101 (Database Integration)

---

## 📖 Learning Resources

- [Bean Validation Guide](https://beanvalidation.org/)
- [Spring Validation](https://spring.io/guides/gs/validating-form-input/)
- [JSR-303 Annotations](https://docs.oracle.com/javaee/7/api/javax/validation/constraints/package-summary.html)

---

## 💡 Notes

- Validation happens before data reaches service layer
- @Valid triggers validation automatically
- Can create custom validators for complex rules
- Error messages should be user-friendly

---

**Created**: December 24, 2025  
**Last Updated**: December 24, 2025  
**Status**: To Do
