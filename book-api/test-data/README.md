# 📚 Test Data for Book API

This folder contains sample data and scripts to test your Book API.

## 📁 Files

### JSON Test Data
- **book1.json** - Clean Code (Programming book)
- **book2.json** - 1984 (Dystopian Fiction)
- **book3.json** - The Hobbit (Fantasy)
- **book4.json** - Harry Potter (Fantasy)
- **book5.json** - The Pragmatic Programmer (Programming)
- **update-book.json** - Updated version of a book

### Scripts
- **test-api.ps1** - PowerShell script to test all API endpoints automatically

---

## 🚀 Quick Start

### 1. Make Sure App is Running
```powershell
cd C:\Users\mvferreira\Documents\java_project\book-api
java -jar target\book-api-0.0.1-SNAPSHOT.jar
```

### 2. Run the Test Script (in a NEW terminal)
```powershell
cd C:\Users\mvferreira\Documents\java_project\book-api
.\test-data\test-api.ps1
```

This will automatically:
- ✅ Check if database is empty
- ✅ Create 3 books
- ✅ Get all books
- ✅ Get book by ID
- ✅ Update a book
- ✅ Delete a book
- ✅ Verify deletion

---

## 📝 Manual Testing

### Create a Book
```powershell
$book = Get-Content test-data\book1.json -Raw
Invoke-WebRequest -Uri "http://localhost:8080/api/books" -Method POST -Body $book -ContentType "application/json" -UseBasicParsing
```

### Get All Books
```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/books" -Method GET -UseBasicParsing | Select-Object -ExpandProperty Content
```

### Get Book by ID (replace 1 with actual ID)
```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/books/1" -Method GET -UseBasicParsing | Select-Object -ExpandProperty Content
```

### Update Book (replace 1 with actual ID)
```powershell
$update = Get-Content test-data\update-book.json -Raw
Invoke-WebRequest -Uri "http://localhost:8080/api/books/1" -Method PUT -Body $update -ContentType "application/json" -UseBasicParsing
```

### Delete Book (replace 1 with actual ID)
```powershell
Invoke-WebRequest -Uri "http://localhost:8080/api/books/1" -Method DELETE -UseBasicParsing
```

---

## 🔍 Check Database with H2 Console

1. Open browser: http://localhost:8080/h2-console
2. Login:
   - JDBC URL: `jdbc:h2:mem:bookdb`
   - Username: `sa`
   - Password: (empty)
3. Run SQL:
   ```sql
   SELECT * FROM books;
   ```

---

## 📚 Add Your Own Test Data

Create a new JSON file:

```json
{
  "title": "Your Book Title",
  "author": "Author Name",
  "genre": "Genre"
}
```

Then test it:
```powershell
$myBook = Get-Content test-data\your-book.json -Raw
Invoke-WebRequest -Uri "http://localhost:8080/api/books" -Method POST -Body $myBook -ContentType "application/json" -UseBasicParsing
```

---

## 🎯 What to Try

1. **Create multiple books** using the JSON files
2. **Query all books** and see them in JSON format
3. **Update a book** and verify the change
4. **Delete a book** and verify it's gone
5. **Check H2 Console** to see the database table
6. **Stop and restart the app** - notice data is lost (in-memory database)

---

## 💡 Tips

- IDs start at 1 and auto-increment
- Data is lost when you stop the app (H2 in-memory)
- Use H2 Console to debug database issues
- Watch application logs to see SQL queries
- Integration tests use the same endpoints!
