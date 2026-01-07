# ========================================
# Book API - Manual Testing Commands
# ========================================
# Copy and paste these commands to test your API manually
# ========================================

# 1. GET All Books
Invoke-WebRequest -Uri "http://localhost:8080/api/books" -Method GET -UseBasicParsing | Select-Object -ExpandProperty Content

# 2. Create a Book (inline)
$body = '{"title":"1984","author":"George Orwell","genre":"Dystopian Fiction"}'
Invoke-WebRequest -Uri "http://localhost:8080/api/books" -Method POST -Body $body -ContentType "application/json" -UseBasicParsing | Select-Object -ExpandProperty Content

# 3. Create a Book (from JSON file)
$book = Get-Content "src\test\resources\test-data\book1.json" -Raw
Invoke-WebRequest -Uri "http://localhost:8080/api/books" -Method POST -Body $book -ContentType "application/json" -UseBasicParsing | Select-Object -ExpandProperty Content

# 4. Get Book by ID (replace 1 with actual ID)
Invoke-WebRequest -Uri "http://localhost:8080/api/books/1" -Method GET -UseBasicParsing | Select-Object -ExpandProperty Content

# 5. Update a Book (replace 1 with actual ID)
$update = '{"title":"1984 (Updated)","author":"George Orwell","genre":"Dystopian Fiction"}'
Invoke-WebRequest -Uri "http://localhost:8080/api/books/1" -Method PUT -Body $update -ContentType "application/json" -UseBasicParsing | Select-Object -ExpandProperty Content

# 6. Delete a Book (replace 1 with actual ID)
Invoke-WebRequest -Uri "http://localhost:8080/api/books/1" -Method DELETE -UseBasicParsing

# 7. Get All Books (verify deletion)
Invoke-WebRequest -Uri "http://localhost:8080/api/books" -Method GET -UseBasicParsing | Select-Object -ExpandProperty Content
