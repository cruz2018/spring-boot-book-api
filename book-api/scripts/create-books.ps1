# CREATE BOOKS - Automatic Script
# This script creates test books in your database

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "BOOK CREATION SCRIPT" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan

$apiUrl = "http://localhost:8080/api/books"
$jsonFolder = "src\test\resources\test-data"

# STEP 1: Check if App is Running
Write-Host "STEP 1: Checking if your app is running..." -ForegroundColor Yellow
Write-Host "         Trying to connect to: $apiUrl" -ForegroundColor Gray

try {
    $testRequest = Invoke-WebRequest -Uri $apiUrl -Method GET -UseBasicParsing -TimeoutSec 3 -ErrorAction Stop
    Write-Host "SUCCESS! App is running!" -ForegroundColor Green
} catch {
    Write-Host "`nERROR: Cannot connect to app!" -ForegroundColor Red
    Write-Host "`nTo start the app, run:" -ForegroundColor Yellow
    Write-Host "  cd C:\Users\mvferreira\Documents\java_project\book-api" -ForegroundColor Cyan
    Write-Host "  java -jar target\book-api-0.0.1-SNAPSHOT.jar" -ForegroundColor Cyan
    Write-Host ""
    exit 1
}

Start-Sleep -Seconds 1

# STEP 2: Show Current Books
Write-Host "`nSTEP 2: Checking current books in database..." -ForegroundColor Yellow
$currentBooksResponse = Invoke-WebRequest -Uri $apiUrl -Method GET -UseBasicParsing
$currentBooks = $currentBooksResponse.Content | ConvertFrom-Json
Write-Host "         Current book count: $($currentBooks.Count)" -ForegroundColor Gray

Start-Sleep -Seconds 1

# STEP 3: Create Books from JSON Files
Write-Host "`nSTEP 3: Creating books from JSON files..." -ForegroundColor Yellow

$jsonFiles = @("book1.json", "book2.json", "book3.json", "book4.json", "book5.json")
$successCount = 0

foreach ($fileName in $jsonFiles) {
    Write-Host "`n  Processing: $fileName" -ForegroundColor Cyan
    
    $fullPath = Join-Path $jsonFolder $fileName
    Write-Host "    File path: $fullPath" -ForegroundColor Gray
    
    if (Test-Path $fullPath) {
        Write-Host "    File found!" -ForegroundColor Gray
        
        $jsonContent = Get-Content $fullPath -Raw
        $bookInfo = $jsonContent | ConvertFrom-Json
        Write-Host "    Book: '$($bookInfo.title)' by $($bookInfo.author)" -ForegroundColor Gray
        
        try {
            Write-Host "    Sending POST request to API..." -ForegroundColor Gray
            $createResponse = Invoke-WebRequest -Uri $apiUrl -Method POST -Body $jsonContent -ContentType "application/json" -UseBasicParsing
            $createdBook = $createResponse.Content | ConvertFrom-Json
            
            Write-Host "    CREATED!" -ForegroundColor Green
            Write-Host "       Database ID: $($createdBook.id)" -ForegroundColor Green
            Write-Host "       Title: $($createdBook.title)" -ForegroundColor Green
            Write-Host "       Author: $($createdBook.author)" -ForegroundColor Green
            Write-Host "       Genre: $($createdBook.genre)" -ForegroundColor Green
            
            $successCount++
            
        } catch {
            Write-Host "    FAILED to create book!" -ForegroundColor Red
            Write-Host "       Error: $_" -ForegroundColor Red
        }
        
    } else {
        Write-Host "    WARNING: File not found!" -ForegroundColor Yellow
        Write-Host "       Expected at: $fullPath" -ForegroundColor Yellow
    }
    
    Start-Sleep -Milliseconds 500
}

# STEP 4: Show All Books
Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "STEP 4: Final Results" -ForegroundColor Yellow
Write-Host "========================================" -ForegroundColor Cyan

$finalResponse = Invoke-WebRequest -Uri $apiUrl -Method GET -UseBasicParsing
$allBooks = $finalResponse.Content | ConvertFrom-Json

Write-Host "`nSUMMARY:" -ForegroundColor Cyan
Write-Host "   Books created this run: $successCount" -ForegroundColor White
Write-Host "   Total books in database: $($allBooks.Count)" -ForegroundColor White

Write-Host "`nALL BOOKS IN DATABASE:" -ForegroundColor Cyan
if ($allBooks.Count -eq 0) {
    Write-Host "   (No books found)" -ForegroundColor Gray
} else {
    foreach ($book in $allBooks) {
        Write-Host "   Book ID: $($book.id)" -ForegroundColor White
        Write-Host "      Title:  $($book.title)" -ForegroundColor White
        Write-Host "      Author: $($book.author)" -ForegroundColor White
        Write-Host "      Genre:  $($book.genre)" -ForegroundColor White
        Write-Host ""
    }
}

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "SCRIPT COMPLETED!" -ForegroundColor Green
Write-Host "========================================`n" -ForegroundColor Cyan

Write-Host "NEXT STEPS:" -ForegroundColor Yellow
Write-Host "  1. Check H2 Console: http://localhost:8080/h2-console" -ForegroundColor White
Write-Host "  2. Query database: SELECT * FROM books;" -ForegroundColor White
Write-Host "  3. Test more API endpoints with the script in manual-tests.ps1" -ForegroundColor White
Write-Host ""
