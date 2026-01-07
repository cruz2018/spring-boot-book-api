# 📚 Key Learning: JPA Entity Mapping

## What is JPA Entity Mapping? 🎯

**JPA (Java Persistence API)** is a way to map Java objects to database tables automatically. Instead of writing SQL, you use annotations on your Java classes.

---

## The Problem It Solves

### **Without JPA (Manual SQL):**
```java
// You have to write SQL manually
String sql = "INSERT INTO books (title, author, genre) VALUES (?, ?, ?)";
PreparedStatement stmt = connection.prepareStatement(sql);
stmt.setString(1, book.getTitle());
stmt.setString(2, book.getAuthor());
stmt.setString(3, book.getGenre());
stmt.executeUpdate();
```

**Problems:**
- ❌ Lots of boilerplate code
- ❌ Error-prone (typos in SQL)
- ❌ Mix of Java and SQL
- ❌ Hard to maintain

### **With JPA (Annotations):**
```java
// Just save the object!
bookRepository.save(book);  // JPA handles SQL automatically
```

**Benefits:**
- ✅ Clean Java code
- ✅ No manual SQL
- ✅ Type-safe
- ✅ Easy to maintain

---

## How Entity Mapping Works

### **Step 1: Mark the Class as an Entity**

```java
@Entity  // ← "This class maps to a database table"
@Table(name = "books")  // ← Optional: specify table name
public class Book {
    // fields...
}
```

**What happens:**
- Spring/Hibernate sees `@Entity`
- Creates a table named "books" in the database
- Maps each field to a column

---

### **Step 2: Define the Primary Key**

```java
@Id  // ← "This is the primary key"
@GeneratedValue(strategy = GenerationType.IDENTITY)  // ← "Auto-increment"
private Long id;
```

**What happens:**
- `@Id` → Database creates PRIMARY KEY constraint
- `@GeneratedValue` → Database auto-generates values (1, 2, 3...)
- `IDENTITY` strategy → Uses database's auto-increment feature

**SQL Equivalent:**
```sql
CREATE TABLE books (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ...
);
```

---

### **Step 3: Map Other Fields**

```java
@Column(nullable = false)  // ← "This column cannot be NULL"
private String title;

private String author;  // ← JPA creates column automatically (default settings)

@Column(length = 50)  // ← Custom column length
private String genre;
```

**What happens:**
- Each field becomes a database column
- `@Column` lets you customize (nullable, length, unique, etc.)
- Without `@Column`, JPA uses defaults

**SQL Equivalent:**
```sql
CREATE TABLE books (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255),
    genre VARCHAR(50)
);
```

---

## Complete Example

### **Your Book.java:**
```java
@Entity  // 1. Mark as entity
@Table(name = "books")  // 2. Table name
public class Book {
    
    @Id  // 3. Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // 4. Auto-increment
    private Long id;
    
    @Column(nullable = false)  // 5. NOT NULL constraint
    private String title;
    
    @Column(nullable = false)
    private String author;
    
    private String genre;  // 6. Default column
    
    // Getters, setters, constructors...
}
```

### **What JPA Creates in Database:**
```sql
CREATE TABLE books (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    genre VARCHAR(255)
);
```

---

## The Magic: How It Works at Runtime

### **When you do this:**
```java
Book book = new Book(null, "Clean Code", "Martin", "Programming");
bookRepository.save(book);
```

### **JPA does this automatically:**
```
1. Analyze Book class annotations
2. Generate SQL: INSERT INTO books (title, author, genre) VALUES ('Clean Code', 'Martin', 'Programming')
3. Execute SQL
4. Get generated ID from database (e.g., 1)
5. Set book.setId(1)
6. Return book with ID
```

---

## Common Annotations Reference

| Annotation | Purpose | Example |
|------------|---------|---------|
| `@Entity` | Mark class as database entity | `@Entity public class Book` |
| `@Table` | Specify table name | `@Table(name = "books")` |
| `@Id` | Mark as primary key | `@Id private Long id` |
| `@GeneratedValue` | Auto-generate values | `@GeneratedValue(strategy = IDENTITY)` |
| `@Column` | Customize column | `@Column(nullable = false, length = 100)` |
| `@Transient` | Don't save to database | `@Transient private String temp` |

---

## Object-Relational Mapping (ORM)

**JPA is an ORM framework** - it maps objects to relational databases:

```
Java Object (Book)          Database Table (books)
─────────────────          ──────────────────────
Class: Book           →     Table: books
Field: id             →     Column: id (BIGINT)
Field: title          →     Column: title (VARCHAR)
Field: author         →     Column: author (VARCHAR)
Instance: book1       →     Row: (1, 'Clean Code', 'Martin', 'Programming')
```

---

## Why This Matters

### **Benefit 1: Focus on Objects, Not SQL**
```java
// Think in Java terms
Book book = new Book();
book.setTitle("Clean Code");
bookRepository.save(book);  // JPA handles SQL
```

### **Benefit 2: Database Independence**
Change from H2 → PostgreSQL → MySQL? Just change the database URL. Your code stays the same!

### **Benefit 3: Type Safety**
```java
book.setTitle("Valid");  // ✅ Compiler checks type
// vs SQL:
stmt.setString(1, 123);  // ❌ Runtime error!
```

### **Benefit 4: Less Code**
- No manual SQL statements
- No result set parsing
- No connection management

---

## Real-World Analogy

**JPA is like a translator:**

```
You speak: "Save this book object"
        ↓
JPA translates to: "INSERT INTO books VALUES (...)"
        ↓
Database understands and executes
        ↓
JPA translates response back: "Here's your book with ID"
```

You never have to learn the database's language (SQL) - JPA handles the translation!

---

## Summary

**JPA Entity Mapping** = Automatic conversion between Java objects and database tables

**Key Points:**
1. ✅ Use `@Entity` to mark classes
2. ✅ Use `@Id` for primary keys
3. ✅ Use `@Column` to customize fields
4. ✅ JPA generates SQL automatically
5. ✅ Focus on Java code, not SQL

**Your Achievement:**
You've successfully mapped the `Book` class to the `books` table, enabling automatic database operations without writing SQL!
