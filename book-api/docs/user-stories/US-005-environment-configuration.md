# US-005: Environment Configuration

## User Story
**As a** DevOps engineer  
**I want** different configurations for dev, test, and production environments  
**So that** I can safely deploy the application with appropriate settings for each environment

## Acceptance Criteria
- [ ] Dev profile uses file-based H2 database with console enabled
- [ ] Test profile uses in-memory H2 database (reset on each run)
- [ ] Prod profile uses production database with security enabled
- [ ] Easy profile switching via command line or environment variable
- [ ] Sensitive data (passwords) not hardcoded
- [ ] Different logging levels per environment

## Technical Tasks
- **BOOK-105**: Application Profiles
  - Create application-dev.properties
  - Create application-test.properties
  - Create application-prod.properties
  - Configure profile-specific database settings
  - Set up environment-based logging
  - Document profile activation methods

## Business Value
**Priority**: Medium  
**Story Points**: 3

Enables safe deployment across environments and follows DevOps best practices.

## Status
⏳ **PENDING** - Scheduled after BOOK-104

## Expected Configuration

**Dev Profile** (development):
- File-based H2 database
- H2 console enabled
- Debug logging
- Detailed error messages

**Test Profile** (automated testing):
- In-memory H2 database
- Fast startup/teardown
- Minimal logging
- Predictable state

**Prod Profile** (production):
- PostgreSQL/MySQL (future)
- H2 console disabled
- Error logging only
- Secure error messages

## Related Files (to be created/modified)
- `src/main/resources/application-dev.properties` (NEW)
- `src/main/resources/application-test.properties` (NEW)
- `src/main/resources/application-prod.properties` (NEW)
- `src/main/resources/application.properties` (Update - common settings)
