# 📚 Key Learning: H2 Database Configuration

## What is H2 Database? 🎯

**H2** is a lightweight Java database that's perfect for:
- ✅ Development and testing
- ✅ Learning Spring Boot
- ✅ Embedded in your application (no separate install)
- ✅ Can run in-memory OR file-based

**Think of it as:** A database that's built into your app!

---

## Why H2 for Learning?

### **Traditional Database (PostgreSQL, MySQL):**
```
1. Download and install database server
2. Set up admin user/password
3. Create database
4. Configure connection
5. Run database as separate service
6. Deal with networking issues
```

### **H2 Database:**
```
1. Add dependency to pom.xml
2. Configure in application.properties
3. Done! ✅
```

**H2 = Zero setup, perfect for learning!**

---

## H2 Configuration Explained

### **Complete Configuration:**
```properties
# Database Connection
spring.datasource.url=jdbc:h2:file:./data/bookdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# H2 Console Configuration
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

Let's break down each line!

---

## Database Connection Settings

### **1. Database URL**
```properties
spring.datasource.url=jdbc:h2:file:./data/bookdb
#                     ─┬─  ─┬─ ─┬── ────┬────
#                      │    │   │       │
#                   Protocol │  Mode    Database
#                          Database     Name/Path
#                           Type
```

**Breaking it down:**
- `jdbc:` = Java Database Connectivity protocol
- `h2:` = H2 database type
- `file:` = Store in file (not memory)
- `./data/bookdb` = File location
  - `./` = Current directory
  - `data/` = Subfolder
  - `bookdb` = Database name

**Result:** Creates `data/bookdb.mv.db` file

---

### **Different URL Options:**

#### **Option 1: In-Memory (Temporary)**
```properties
spring.datasource.url=jdbc:h2:mem:bookdb
#                                  ^^^
#                              in memory
```
- Stored in RAM
- Fast
- Data lost on restart
- Good for: Tests

#### **Option 2: File-Based (Persistent)** ✅
```properties
spring.datasource.url=jdbc:h2:file:./data/bookdb
#                                   ^^^^
#                               file on disk
```
- Stored on hard drive
- Survives restarts
- Creates physical file
- Good for: Development, production

#### **Option 3: Absolute Path**
```properties
spring.datasource.url=jdbc:h2:file:C:/Users/mvferreira/database/bookdb
```
- Full path to database
- Easier to find
- Less portable

#### **Option 4: Relative Path** ✅ (Your choice)
```properties
spring.datasource.url=jdbc:h2:file:./data/bookdb
```
- Relative to project folder
- Portable (works on any computer)
- Professional choice

---

### **2. Driver Class Name**
```properties
spring.datasource.driverClassName=org.h2.Driver
```

**What it does:**
- Tells Spring which database driver to use
- H2 driver translates Java commands to H2 SQL
- Usually auto-detected, but explicit is better

**Analogy:** Like telling GPS which car you're driving (car, truck, bicycle)

---

### **3. Username & Password**
```properties
spring.datasource.username=sa
spring.datasource.password=
```

**What it means:**
- `sa` = "System Administrator" (H2 default username)
- Empty password = No password (development only!)

**Production would be:**
```properties
spring.datasource.username=bookapi_user
spring.datasource.password=${DB_PASSWORD}  # From environment variable
```

---

## JPA Configuration Settings

### **4. Database Platform (Dialect)**
```properties
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
```

**What it does:**
- Tells Hibernate which SQL dialect to use
- Different databases have slightly different SQL
- H2Dialect = H2-specific SQL features

**Example difference:**
```sql
-- PostgreSQL:
CREATE SEQUENCE book_seq;

-- H2:
CREATE SEQUENCE book_seq AUTO_INCREMENT;
```

Dialect ensures correct SQL for your database!

---

### **5. DDL Auto (Critical Setting!)**
```properties
spring.jpa.hibernate.ddl-auto=update
```

**What it does:** Controls how Hibernate manages database schema

**Options:**

| Value | Behavior | Use Case |
|-------|----------|----------|
| `none` | Do nothing | Production (manual migrations) |
| `validate` | Check schema matches entities | Production (verify only) |
| `update` | Add new columns/tables, keep data ✅ | Development (your choice) |
| `create` | Drop and recreate on each start | Testing (fresh start) |
| `create-drop` | Create on start, drop on stop | Testing (cleanup) |

**Your Setting:** `update`
- ✅ Keeps existing data
- ✅ Adds new columns when you add fields
- ✅ Never deletes data
- ✅ Perfect for development

**What happens with update:**
```
App Start #1:
  - Creates 'books' table
  - Creates columns: id, title, author, genre

You add new field to Book.java:
  private String publisher;

App Start #2:
  - Sees new field
  - Adds 'publisher' column to table
  - Keeps all existing data! ✅
```

---

### **6. Show SQL**
```properties
spring.jpa.show-sql=true
```

**What it does:** Prints SQL queries to console

**Console output:**
```
Hibernate: insert into books (author, genre, title, id) values (?, ?, ?, ?)
Hibernate: select book0_.id as id1_0_, book0_.author as author2_0_, book0_.genre as genre3_0_, book0_.title as title4_0_ from books book0_
```

**Why useful:**
- ✅ See what queries JPA generates
- ✅ Debug slow queries
- ✅ Learn SQL
- ❌ Disable in production (too much logging)

---

## H2 Console Configuration

### **7. Enable H2 Console**
```properties
spring.h2.console.enabled=true
```

**What it does:** Enables web-based database browser

**Access at:** http://localhost:8080/h2-console

**What you can do:**
- Browse tables
- Run SQL queries
- See data visually
- Export data

---

### **8. Console Path**
```properties
spring.h2.console.path=/h2-console
```

**What it does:** Sets URL path for console

**Could be changed to:**
```properties
spring.h2.console.path=/admin/database
# Access at: http://localhost:8080/admin/database
```

---

## H2 Console Usage

### **Step 1: Open in Browser**
```
http://localhost:8080/h2-console
```

### **Step 2: Login Screen**
```
JDBC URL:  jdbc:h2:file:./data/bookdb  ← Must match application.properties!
Username:  sa
Password:  (leave empty)
```

### **Step 3: Run Queries**
```sql
-- See all books
SELECT * FROM books;

-- Count books
SELECT COUNT(*) FROM books;

-- Find by author
SELECT * FROM books WHERE author = 'Robert C. Martin';

-- Delete a book
DELETE FROM books WHERE id = 1;
```

---

## File Structure Created by H2

### **When you use file-based H2:**

```
book-api/
├── data/
│   ├── bookdb.mv.db         ← Main database file (20 KB with 5 books)
│   └── bookdb.trace.db      ← Error/trace log
├── src/
├── target/
└── application.properties
```

**bookdb.mv.db:**
- Binary file (not human-readable)
- Contains all your data
- Can be copied for backup
- Can be deleted to start fresh

**bookdb.trace.db:**
- Log file
- Errors and warnings
- Can be deleted safely

---

## Common Configuration Patterns

### **Development (Your Current Setup):**
```properties
spring.datasource.url=jdbc:h2:file:./data/bookdb
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
spring.jpa.show-sql=true
```
- File-based for persistence
- Console enabled for debugging
- SQL logging enabled

### **Testing:**
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=create-drop
spring.h2.console.enabled=false
spring.jpa.show-sql=false
```
- In-memory for speed
- Fresh database for each test
- No console or logging

### **Production (Don't use H2!):**
```properties
# Use PostgreSQL or MySQL instead:
spring.datasource.url=jdbc:postgresql://localhost:5432/bookdb
spring.jpa.hibernate.ddl-auto=validate
spring.h2.console.enabled=false
```
- Real database server
- Validate-only (no auto-changes)
- No H2 console

---

## Troubleshooting Common Issues

### **Issue 1: Can't access H2 Console**
```
Error: Cannot access /h2-console
```

**Solution:**
```properties
spring.h2.console.enabled=true  # Check this is true
```

---

### **Issue 2: Wrong JDBC URL in Console**
```
Error: Database not found
```

**Problem:**
```
Console JDBC URL: jdbc:h2:mem:bookdb        ❌ Wrong!
Actual database:  jdbc:h2:file:./data/bookdb
```

**Solution:** Use exact URL from application.properties

---

### **Issue 3: Data disappears on restart**
```
Created books, restart app, books gone!
```

**Problem:**
```properties
spring.datasource.url=jdbc:h2:mem:bookdb  # In-memory!
```

**Solution:**
```properties
spring.datasource.url=jdbc:h2:file:./data/bookdb  # File-based!
```

---

### **Issue 4: Database locked**
```
Error: Database may be already in use
```

**Cause:** Two applications accessing same database file

**Solution:** Stop all Java processes:
```powershell
Get-Process -Name java | Stop-Process -Force
```

---

## Upgrading to Production Database

### **When you're ready for production:**

**Step 1:** Change dependency in pom.xml:
```xml
<!-- Remove or comment out H2 -->
<!--<dependency>-->
<!--    <groupId>com.h2database</groupId>-->
<!--</dependency>-->

<!-- Add PostgreSQL or MySQL -->
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
</dependency>
```

**Step 2:** Change application.properties:
```properties
# Old (H2):
spring.datasource.url=jdbc:h2:file:./data/bookdb
spring.datasource.driver-class-name=org.h2.Driver

# New (PostgreSQL):
spring.datasource.url=jdbc:postgresql://localhost:5432/bookdb
spring.datasource.driver-class-name=org.postgresql.Driver
spring.datasource.username=postgres
spring.datasource.password=secret
```

**Step 3:** Your code stays the same! ✅
```java
// No changes needed - that's the power of JPA!
@Autowired
private BookRepository bookRepository;
```

---

## Summary

**H2 Configuration** = Settings that control your embedded database

**Key Settings:**
1. ✅ `url` - Where to store database (memory vs file)
2. ✅ `username/password` - Authentication (sa/empty for dev)
3. ✅ `ddl-auto` - How to manage schema (update for dev)
4. ✅ `show-sql` - See generated SQL (true for learning)
5. ✅ `console.enabled` - Enable web browser (true for debugging)

**Your Configuration:**
- ✅ File-based storage (persistent)
- ✅ Console enabled (easy debugging)
- ✅ SQL logging (learning SQL)
- ✅ Update schema (safe for development)

**Your Achievement:**
You've configured a professional-grade embedded database that:
- Persists data permanently
- Provides visual tools for debugging
- Logs SQL for learning
- Can be upgraded to production databases easily!

🎉 **You're using the same database configuration pattern used by professional Spring Boot developers worldwide!**
