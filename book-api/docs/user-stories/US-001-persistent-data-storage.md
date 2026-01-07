# US-001: Persistent Data Storage

## User Story
**As an** API consumer  
**I want** book data to persist across application restarts  
**So that** I don't lose data when the server goes down or restarts

## Acceptance Criteria
- [ ] Books created via POST /api/books are stored in a database
- [ ] Data survives application restart
- [ ] GET /api/books returns all previously created books after restart
- [ ] No data loss occurs during normal shutdown/startup

## Technical Tasks
- **BOOK-101**: Database Integration
  - Replace HashMap with H2 database
  - Add JPA entities and repositories
  - Configure file-based storage

## Business Value
**Priority**: High  
**Story Points**: 5

Ensures data reliability and prevents customer frustration from lost data.

## Status
✅ **COMPLETED** - Verified with 5 books persisting across restarts

## Related Files
- `src/main/java/com/example/bookapi/Book.java` (Entity)
- `src/main/java/com/example/bookapi/BookRepository.java` (Repository)
- `src/main/java/com/example/bookapi/BookService.java` (Service)
- `src/main/resources/application.properties` (Database config)
- `data/bookdb.mv.db` (H2 database file)
