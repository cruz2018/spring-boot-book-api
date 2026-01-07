# ========================================
# Validation Testing Script
# ========================================
# Tests that validation annotations work correctly
# ========================================

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "VALIDATION TESTING" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan

# Test 1: Empty Title (should fail)
Write-Host "Test 1: Empty Title (should fail)" -ForegroundColor Yellow
$invalidBook1 = @{
    title = ""
    author = "Test Author"
    genre = "Test Genre"
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/books" -Method POST -Body $invalidBook1 -ContentType "application/json" -UseBasicParsing
    Write-Host "❌ FAILED: Should have rejected empty title" -ForegroundColor Red
} catch {
    Write-Host "✅ PASSED: Validation caught empty title" -ForegroundColor Green
    Write-Host "Error Response:" -ForegroundColor Gray
    $_.ErrorDetails.Message | ConvertFrom-Json | ConvertTo-Json -Depth 3
}

Start-Sleep -Seconds 1

# Test 2: Title Too Long (should fail)
Write-Host "`nTest 2: Title Too Long (>255 chars, should fail)" -ForegroundColor Yellow
$longTitle = "A" * 300
$invalidBook2 = @{
    title = $longTitle
    author = "Test Author"
    genre = "Test Genre"
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/books" -Method POST -Body $invalidBook2 -ContentType "application/json" -UseBasicParsing
    Write-Host "❌ FAILED: Should have rejected long title" -ForegroundColor Red
} catch {
    Write-Host "✅ PASSED: Validation caught title too long" -ForegroundColor Green
    Write-Host "Error Response:" -ForegroundColor Gray
    $_.ErrorDetails.Message | ConvertFrom-Json | ConvertTo-Json -Depth 3
}

Start-Sleep -Seconds 1

# Test 3: Empty Author (should fail)
Write-Host "`nTest 3: Empty Author (should fail)" -ForegroundColor Yellow
$invalidBook3 = @{
    title = "Valid Title"
    author = ""
    genre = "Test Genre"
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/books" -Method POST -Body $invalidBook3 -ContentType "application/json" -UseBasicParsing
    Write-Host "❌ FAILED: Should have rejected empty author" -ForegroundColor Red
} catch {
    Write-Host "✅ PASSED: Validation caught empty author" -ForegroundColor Green
    Write-Host "Error Response:" -ForegroundColor Gray
    $_.ErrorDetails.Message | ConvertFrom-Json | ConvertTo-Json -Depth 3
}

Start-Sleep -Seconds 1

# Test 4: Valid Book (should succeed)
Write-Host "`nTest 4: Valid Book (should succeed)" -ForegroundColor Yellow
$validBook = @{
    title = "Clean Code"
    author = "Robert C. Martin"
    genre = "Programming"
} | ConvertTo-Json

try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/books" -Method POST -Body $validBook -ContentType "application/json" -UseBasicParsing
    Write-Host "✅ PASSED: Valid book accepted" -ForegroundColor Green
    $book = $response.Content | ConvertFrom-Json
    Write-Host "Created Book ID: $($book.id)" -ForegroundColor Gray
} catch {
    Write-Host "❌ FAILED: Should have accepted valid book" -ForegroundColor Red
    Write-Host $_.ErrorDetails.Message -ForegroundColor Red
}

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "VALIDATION TESTING COMPLETE" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan
