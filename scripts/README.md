# 📂 Scripts Folder

This folder contains manual testing scripts for the Book API.

## 📁 Files

### **create-books.ps1**
Automatically creates 5 test books in the database.

**Usage:**
```powershell
cd C:\Users\mvferreira\Documents\java_project\book-api
.\scripts\create-books.ps1
```

**What it does:**
- ✅ Checks if app is running
- ✅ Creates 5 books from JSON files in `src/test/resources/test-data/`
- ✅ Shows all books with IDs
- ✅ Color-coded output

---

### **manual-tests.ps1**
Contains individual PowerShell commands for manual testing.

**Usage:** Copy and paste commands individually into PowerShell

**Contains commands for:**
- GET all books
- Create book (inline JSON)
- Create book (from file)
- Get book by ID
- Update book
- Delete book

---

## 🚀 Quick Start

### 1. Start Your Application
```powershell
cd C:\Users\mvferreira\Documents\java_project\book-api
java -jar target\book-api-0.0.1-SNAPSHOT.jar
```

### 2. Run the Auto-Create Script
```powershell
.\scripts\create-books.ps1
```

This will create 5 books automatically!

---

## 📁 Project Structure (Best Practices)

```
book-api/
├── src/
│   ├── main/
│   │   └── java/              (Production code)
│   └── test/
│       ├── java/              (JUnit tests)
│       │   ├── unit/          (Unit tests)
│       │   └── integration/   (Integration tests)
│       └── resources/
│           └── test-data/     (JSON test data)
├── scripts/                   (Manual testing scripts)
│   ├── create-books.ps1      ← Run this to auto-create books
│   ├── manual-tests.ps1      ← Individual test commands
│   └── README.md             ← You are here
├── docs/                      (Documentation)
└── target/                    (Built artifacts)
```

---

## 💡 Tips

- **scripts/** = For manual testing (YOU run these)
- **src/test/java/** = For automated tests (Maven runs these)
- **src/test/resources/test-data/** = Test data (JSON files)

This follows Java/Spring Boot best practices! ✨
