# ========================================
# Book API - Automatic Test Script
# ========================================

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "📚 Creating Books Automatically" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan

$baseUrl = "http://localhost:8080/api/books"

# Test 1: Check if database is empty
Write-Host "📖 Step 1: Checking current books..." -ForegroundColor Yellow
$response = Invoke-WebRequest -Uri $baseUrl -Method GET -UseBasicParsing
Write-Host "Current books: $($response.Content)" -ForegroundColor White
Start-Sleep -Seconds 1

# Test 2: Create Book 1 - Clean Code
Write-Host "`n📖 Step 2: Creating 'Clean Code'..." -ForegroundColor Yellow
$book1 = Get-Content "test-data\book1.json" -Raw
$response = Invoke-WebRequest -Uri $baseUrl -Method POST -Body $book1 -ContentType "application/json" -UseBasicParsing
Write-Host "✅ Created: $($response.Content)" -ForegroundColor Green
Start-Sleep -Seconds 1

# Test 3: Create Book 2 - 1984
Write-Host "`n📖 Step 3: Creating '1984'..." -ForegroundColor Yellow
$book2 = Get-Content "test-data\book2.json" -Raw
$response = Invoke-WebRequest -Uri $baseUrl -Method POST -Body $book2 -ContentType "application/json" -UseBasicParsing
Write-Host "✅ Created: $($response.Content)" -ForegroundColor Green
Start-Sleep -Seconds 1

# Test 4: Create Book 3 - The Hobbit
Write-Host "`n📖 Step 4: Creating 'The Hobbit'..." -ForegroundColor Yellow
$book3 = Get-Content "test-data\book3.json" -Raw
$response = Invoke-WebRequest -Uri $baseUrl -Method POST -Body $book3 -ContentType "application/json" -UseBasicParsing
Write-Host "✅ Created: $($response.Content)" -ForegroundColor Green
Start-Sleep -Seconds 1

# Test 5: Create Book 4 - Harry Potter
Write-Host "`n📖 Step 5: Creating 'Harry Potter'..." -ForegroundColor Yellow
$book4 = Get-Content "test-data\book4.json" -Raw
$response = Invoke-WebRequest -Uri $baseUrl -Method POST -Body $book4 -ContentType "application/json" -UseBasicParsing
Write-Host "✅ Created: $($response.Content)" -ForegroundColor Green
Start-Sleep -Seconds 1

# Test 6: Create Book 5 - The Pragmatic Programmer
Write-Host "`n📖 Step 6: Creating 'The Pragmatic Programmer'..." -ForegroundColor Yellow
$book5 = Get-Content "test-data\book5.json" -Raw
$response = Invoke-WebRequest -Uri $baseUrl -Method POST -Body $book5 -ContentType "application/json" -UseBasicParsing
Write-Host "✅ Created: $($response.Content)" -ForegroundColor Green
Start-Sleep -Seconds 1

# Show all books
Write-Host "`n📖 Step 7: Showing all books in database..." -ForegroundColor Yellow
$response = Invoke-WebRequest -Uri $baseUrl -Method GET -UseBasicParsing
$books = $response.Content | ConvertFrom-Json
Write-Host "✅ Total books in database: $($books.Count)" -ForegroundColor Cyan
Write-Host "`n📚 All Books:" -ForegroundColor White
$books | ForEach-Object {
    Write-Host "  📌 ID: $($_.id) - $($_.title) by $($_.author) [$($_.genre)]" -ForegroundColor White
}

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "✅ Successfully created $($books.Count) books!" -ForegroundColor Green
Write-Host "========================================`n" -ForegroundColor Cyan
