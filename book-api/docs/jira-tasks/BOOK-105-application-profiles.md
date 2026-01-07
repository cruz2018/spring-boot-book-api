# BOOK-105: Configure Application Profiles

## 📋 Task Information

**Type**: Story  
**Priority**: Low  
**Epic**: Configuration Management  
**Sprint**: Sprint 3  
**Story Points**: 2  
**Assignee**: Backend Developer  
**Reporter**: Tech Lead  

---

## 📝 Description

Implement Spring Boot profiles (dev, test, prod) to manage environment-specific configuration. This allows different settings for local development, testing, and production environments.

**Current State**: Single application.properties, same config for all environments  
**Desired State**: Profile-specific properties for dev, test, prod

---

## 🎯 Acceptance Criteria

- [ ] application.properties (default) created
- [ ] application-dev.properties created
- [ ] application-test.properties created
- [ ] application-prod.properties created
- [ ] Different database URLs per profile
- [ ] Different logging levels per profile
- [ ] Different server ports per profile (optional)
- [ ] Active profile selectable via spring.profiles.active
- [ ] Profile indicator in startup logs
- [ ] Documentation updated with profile usage

---

## 🔧 Technical Details

### Profile Files Structure
```
src/main/resources/
├── application.properties           # Default (common config)
├── application-dev.properties       # Development
├── application-test.properties      # Testing
└── application-prod.properties      # Production
```

### Profile Activation
```properties
# In application.properties
spring.profiles.active=dev

# Or via command line
java -jar app.jar --spring.profiles.active=prod

# Or via environment variable
export SPRING_PROFILES_ACTIVE=prod
```

---

## 📚 Implementation Steps

### Step 1: Create Default Properties (15 min)

**application.properties** (common config)
```properties
# Application Info
spring.application.name=book-api
server.port=8080

# JPA Common
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Default profile
spring.profiles.active=dev
```

### Step 2: Create Dev Profile (15 min)

**application-dev.properties**
```properties
# Development Database (H2 in-memory)
spring.datasource.url=jdbc:h2:mem:bookdb-dev
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA Development
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect

# H2 Console (enabled for dev)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Logging (verbose for dev)
logging.level.root=INFO
logging.level.com.example.bookapi=DEBUG
logging.level.org.springframework.web=DEBUG
logging.level.org.hibernate.SQL=DEBUG

# Server
server.port=8080
```

### Step 3: Create Test Profile (15 min)

**application-test.properties**
```properties
# Test Database (H2 in-memory, different DB name)
spring.datasource.url=jdbc:h2:mem:bookdb-test
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA Test
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect

# H2 Console (disabled for tests)
spring.h2.console.enabled=false

# Logging (minimal for tests)
logging.level.root=WARN
logging.level.com.example.bookapi=INFO

# Server (random port for tests)
server.port=0
```

### Step 4: Create Prod Profile (15 min)

**application-prod.properties**
```properties
# Production Database (PostgreSQL - future)
# spring.datasource.url=jdbc:postgresql://localhost:5432/bookdb
# spring.datasource.username=bookapi_user
# spring.datasource.password=${DB_PASSWORD}

# For now, use H2 file-based (data persists)
spring.datasource.url=jdbc:h2:file:./data/bookdb-prod
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA Production
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect

# H2 Console (disabled for prod)
spring.h2.console.enabled=false

# Logging (errors only)
logging.level.root=ERROR
logging.level.com.example.bookapi=INFO

# Server
server.port=8080
```

### Step 5: Add Profile Bean (Optional) (15 min)

**Create config/ProfileConfig.java**
```java
@Configuration
public class ProfileConfig {
    
    @Bean
    @Profile("dev")
    public String devProfile() {
        System.out.println("🔧 DEV PROFILE ACTIVE - Development mode");
        return "dev";
    }
    
    @Bean
    @Profile("test")
    public String testProfile() {
        System.out.println("🧪 TEST PROFILE ACTIVE - Testing mode");
        return "test";
    }
    
    @Bean
    @Profile("prod")
    public String prodProfile() {
        System.out.println("🚀 PROD PROFILE ACTIVE - Production mode");
        return "prod";
    }
}
```

### Step 6: Update Tests (15 min)

**Add to test classes**
```java
@SpringBootTest
@ActiveProfiles("test")  // Force test profile
public class BookControllerIntegrationTest {
    // ...
}
```

### Step 7: Document Usage (15 min)

Create profile switching guide:
- How to run with different profiles
- What each profile configures
- Environment variable setup
- IDE configuration

### Step 8: Test Each Profile (20 min)

Test switching profiles:
```bash
# Dev profile
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# Test profile
mvn test

# Prod profile
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

---

## ✅ Definition of Done

- [ ] All 4 property files created
- [ ] Each profile configured appropriately
- [ ] ProfileConfig bean created
- [ ] Tests use test profile
- [ ] Profile switching tested
- [ ] Documentation created
- [ ] README updated with profile info
- [ ] Team trained on profile usage

---

## 🧪 Testing Strategy

### Test Profile Switching

**Test 1: Dev Profile**
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```
Expected:
- H2 console enabled
- DEBUG logging
- In-memory database
- Port 8080

**Test 2: Test Profile**
```bash
mvn test
```
Expected:
- Minimal logging
- Separate H2 database
- Random port
- Tests pass

**Test 3: Prod Profile**
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```
Expected:
- No H2 console
- ERROR logging only
- File-based database
- Port 8080

---

## 📊 Profile Comparison

| Feature | Dev | Test | Prod |
|---------|-----|------|------|
| Database | H2 in-memory | H2 in-memory | H2 file-based |
| H2 Console | Enabled | Disabled | Disabled |
| Logging | DEBUG | WARN | ERROR |
| DDL Auto | create-drop | create-drop | validate |
| Port | 8080 | Random | 8080 |
| SQL Logging | Yes | No | No |

---

## 📊 Effort Breakdown

| Activity | Estimated Time |
|----------|----------------|
| Create default properties | 15 min |
| Create dev profile | 15 min |
| Create test profile | 15 min |
| Create prod profile | 15 min |
| Add profile bean | 15 min |
| Update tests | 15 min |
| Document usage | 15 min |
| Test each profile | 20 min |
| **Total** | **125 min (~2 hours)** |

---

## 🔗 Related Tasks

- **Blocked By**: BOOK-101 (Database Integration)
- **Blocks**: None
- **Related**: BOOK-106 (Logging)

---

## 📖 Learning Resources

- [Spring Boot Profiles](https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.profiles)
- [Profile-specific Properties](https://www.baeldung.com/spring-profiles)
- [Environment Configuration](https://spring.io/guides/gs/spring-boot/)

---

## 💡 Notes

- Profile names are convention-based
- Can have multiple active profiles
- Command-line profile overrides application.properties
- Environment variables take precedence
- Use @Profile on beans for profile-specific components
- Later: Add staging profile between test and prod

---

## 📝 Profile Usage Commands

```bash
# Run with dev profile
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# Run with prod profile
mvn spring-boot:run -Dspring-boot.run.profiles=prod

# Run JAR with profile
java -jar target/book-api.jar --spring.profiles.active=prod

# Set environment variable (Linux/Mac)
export SPRING_PROFILES_ACTIVE=prod
java -jar target/book-api.jar

# Set environment variable (Windows)
set SPRING_PROFILES_ACTIVE=prod
java -jar target/book-api.jar
```

---

**Created**: December 24, 2025  
**Last Updated**: December 24, 2025  
**Status**: To Do
