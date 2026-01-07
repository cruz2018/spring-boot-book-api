# QA Validation Script for Exception Handling (BOOK-103)
# This script tests error handling for non-existent, negative, and invalid book IDs

function Test-Api {
    param(
        [string]$Method,
        [string]$Url,
        [string]$Body = $null
    )
    Write-Host "\n--- $Method $Url ---"
    try {
        if ($Body) {
            $response = Invoke-WebRequest -Uri $Url -Method $Method -Body $Body -ContentType "application/json" -ErrorAction Stop
        } else {
            $response = Invoke-WebRequest -Uri $Url -Method $Method -ErrorAction Stop
        }
        Write-Host "Status: $($response.StatusCode)"
        Write-Host "Response: $($response.Content)"
    } catch {
        if ($_.Exception.Response) {
            $resp = $_.Exception.Response
            $reader = New-Object System.IO.StreamReader($resp.GetResponseStream())
            $body = $reader.ReadToEnd()
            Write-Host "Status: $($resp.StatusCode)"
            Write-Host "Response: $body"
        } else {
            Write-Host "Error: $($_.Exception.Message)"
        }
    }
}

# 1. GET non-existent book
Test-Api -Method 'GET' -Url 'http://localhost:8080/api/books/999'

# 2. PUT non-existent book
Test-Api -Method 'PUT' -Url 'http://localhost:8080/api/books/999' -Body '{"title":"Test","author":"Test","genre":"Test"}'

# 3. DELETE non-existent book
Test-Api -Method 'DELETE' -Url 'http://localhost:8080/api/books/999'

# 4. GET negative ID
Test-Api -Method 'GET' -Url 'http://localhost:8080/api/books/-1'

# 5. GET invalid ID format
Test-Api -Method 'GET' -Url 'http://localhost:8080/api/books/abc'

# You can add more tests as needed for other endpoints or error scenarios.
