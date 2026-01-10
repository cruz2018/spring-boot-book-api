# 🔧 Installation Guide - Step by Step

Complete guide to set up your development environment and run the Book API project.

---

## Prerequisites Checklist

Before starting, you'll need to install:

- [ ] Java Development Kit (JDK) 17 or higher
- [ ] Apache Maven 3.9 or higher
- [ ] Git version control
- [ ] IDE (IntelliJ IDEA, Eclipse, or VS Code)
- [ ] Postman or curl (for API testing)

---

## Step 1: Install Java Development Kit (JDK)

### Windows

1. **Download JDK 17:**
   - Go to [Oracle JDK Downloads](https://www.oracle.com/java/technologies/downloads/#java17)
   - Or use [Adoptium (OpenJDK)](https://adoptium.net/)
   - Download Windows x64 Installer

2. **Install:**
   - Run the downloaded `.exe` file
   - Follow the installation wizard
   - Note the installation path (e.g., `C:\Program Files\Java\jdk-17`)

3. **Set Environment Variables:**
   - Open "System Properties" → "Environment Variables"
   - Add `JAVA_HOME`:
     - Variable: `JAVA_HOME`
     - Value: `C:\Program Files\Java\jdk-17`
   - Edit `Path` variable:
     - Add: `%JAVA_HOME%\bin`

4. **Verify Installation:**
   ```powershell
   java -version
   ```
   Should show: `java version "17.0.x"`

### macOS

1. **Using Homebrew:**
   ```bash
   brew install openjdk@17
   ```

2. **Add to PATH:**
   ```bash
   echo 'export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc
   source ~/.zshrc
   ```

3. **Verify:**
   ```bash
   java -version
   ```

### Linux (Ubuntu/Debian)

1. **Install:**
   ```bash
   sudo apt update
   sudo apt install openjdk-17-jdk
   ```

2. **Verify:**
   ```bash
   java -version
   ```

---

## Step 2: Install Apache Maven

### Windows

1. **Download Maven:**
   - Go to [Maven Download Page](https://maven.apache.org/download.cgi)
   - Download `apache-maven-3.9.x-bin.zip`

2. **Extract:**
   - Extract to `C:\Program Files\apache-maven-3.9.x`

3. **Set Environment Variables:**
   - Add `MAVEN_HOME`:
     - Variable: `MAVEN_HOME`
     - Value: `C:\Program Files\apache-maven-3.9.x`
   - Edit `Path`:
     - Add: `%MAVEN_HOME%\bin`

4. **Verify:**
   ```powershell
   mvn -version
   ```

### macOS

1. **Using Homebrew:**
   ```bash
   brew install maven
   ```

2. **Verify:**
   ```bash
   mvn -version
   ```

### Linux

1. **Install:**
   ```bash
   sudo apt install maven
   ```

2. **Verify:**
   ```bash
   mvn -version
   ```

---

## Step 3: Install Git

### Windows

1. **Download:**
   - Go to [Git for Windows](https://git-scm.com/download/win)
   - Download and run installer

2. **Install:**
   - Use default settings
   - Select "Git from the command line and also from 3rd-party software"

3. **Verify:**
   ```powershell
   git --version
   ```

### macOS

1. **Using Homebrew:**
   ```bash
   brew install git
   ```

2. **Or use Xcode Command Line Tools:**
   ```bash
   xcode-select --install
   ```

3. **Verify:**
   ```bash
   git --version
   ```

### Linux

1. **Install:**
   ```bash
   sudo apt install git
   ```

2. **Verify:**
   ```bash
   git --version
   ```

---

## Step 4: Install IDE (Optional but Recommended)

### Option A: IntelliJ IDEA (Recommended for Java)

1. **Download:**
   - [IntelliJ IDEA Community Edition](https://www.jetbrains.com/idea/download/) (Free)

2. **Install:**
   - Run installer
   - Follow setup wizard
   - Install recommended plugins

3. **Import Project:**
   - Open IntelliJ
   - File → Open
   - Select `pom.xml` file
   - Choose "Open as Project"
   - Wait for Maven to download dependencies

### Option B: Visual Studio Code

1. **Download:**
   - [VS Code](https://code.visualstudio.com/)

2. **Install Extensions:**
   - Extension Pack for Java
   - Spring Boot Extension Pack
   - Maven for Java

3. **Open Project:**
   - File → Open Folder
   - Select project directory

### Option C: Eclipse

1. **Download:**
   - [Eclipse IDE for Java Developers](https://www.eclipse.org/downloads/)

2. **Import Project:**
   - File → Import → Maven → Existing Maven Projects
   - Select project directory

---

## Step 5: Clone and Set Up the Project

### 5.1 Clone Repository

```bash
# Navigate to your projects directory
cd ~/Documents  # or C:\Users\YourName\Documents on Windows

# Clone the repository
git clone https://github.com/cruz2018/spring-boot-book-api.git

# Navigate into project
cd spring-boot-book-api
```

### 5.2 Build the Project

```bash
# Clean and install dependencies
mvn clean install
```

**What happens:**
- Downloads all dependencies from Maven Central
- Compiles source code
- Runs all 37 tests
- Generates JAR file in `target/` directory
- Creates test coverage report

**Expected output:**
```
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  45.123 s
[INFO] Finished at: 2026-01-07T10:30:00-03:00
[INFO] ------------------------------------------------------------------------
```

**If build fails:**
- Check Java version: `java -version` (must be 17+)
- Check Maven version: `mvn -version` (must be 3.9+)
- Delete `target/` folder and try again
- Check internet connection (Maven downloads dependencies)

### 5.3 Run the Application

**Option 1: Using Maven**
```bash
mvn spring-boot:run
```

**Option 2: Using Java**
```bash
java -jar target/bookapi-0.0.1-SNAPSHOT.jar
```

**Option 3: From IDE**
- Right-click `BookApiApplication.java`
- Select "Run 'BookApiApplication'"

**Expected output:**
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.2.0)

...
Started BookApiApplication in 2.345 seconds
```

**Server is running at:** `http://localhost:8080`

---

## Step 6: Verify Installation

### 6.1 Test API Endpoints

**Using curl (Command Line):**

```bash
# Create a book
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Effective Java",
    "author": "Joshua Bloch",
    "isbn": "978-0134685991",
    "publishedYear": 2018
  }'

# Get all books
curl http://localhost:8080/api/books
```

**Using PowerShell:**

```powershell
# Create a book
Invoke-RestMethod -Uri "http://localhost:8080/api/books" `
  -Method Post `
  -ContentType "application/json" `
  -Body '{"title":"Effective Java","author":"Joshua Bloch","isbn":"978-0134685991","publishedYear":2018}'

# Get all books
Invoke-RestMethod -Uri "http://localhost:8080/api/books" -Method Get
```

**Using Postman:**

1. Import collection from `QA/BookAPI-Postman-Collection.json`
2. Run "Create Book" request
3. Run "Get All Books" request

### 6.2 Access H2 Database Console

1. **Open browser:** `http://localhost:8080/h2-console`

2. **Login with:**
   - JDBC URL: `jdbc:h2:file:./data/bookdb`
   - Username: `sa`
   - Password: `password`

3. **Run SQL:**
   ```sql
   SELECT * FROM BOOK;
   ```

### 6.3 Run Tests

```bash
# Run all tests
mvn test

# Run with coverage report
mvn clean test jacoco:report
```

**View coverage:** Open `target/site/jacoco/index.html` in browser

---

## Step 7: Troubleshooting

### Issue: "mvn command not found"

**Solution:**
- Maven not in PATH
- Verify installation: Find `mvn.cmd` (Windows) or `mvn` (Mac/Linux)
- Add Maven `bin` directory to PATH
- Restart terminal

### Issue: "JAVA_HOME not set"

**Solution:**
```bash
# Windows
set JAVA_HOME=C:\Program Files\Java\jdk-17

# Mac/Linux
export JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk-17.jdk/Contents/Home
```

### Issue: "Port 8080 already in use"

**Solution:**

**Option 1: Change port in `application.properties`:**
```properties
server.port=8081
```

**Option 2: Kill process using port 8080:**

Windows:
```powershell
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

Mac/Linux:
```bash
lsof -i :8080
kill -9 <PID>
```

### Issue: Tests failing

**Solution:**
- Ensure H2 database is not locked
- Delete `data/bookdb.mv.db` and restart
- Run `mvn clean install` to rebuild

### Issue: Dependencies not downloading

**Solution:**
- Check internet connection
- Delete `~/.m2/repository` (Maven cache)
- Run `mvn clean install -U` (force update)

---

## Step 8: Next Steps

✅ **Installation Complete!**

Now you can:

1. **Explore the Code:**
   - Open `src/main/java/com/example/bookapi/`
   - Read through each class
   - Understand the architecture

2. **Run Tests:**
   - Explore `src/test/java/`
   - Run individual tests
   - Check coverage reports

3. **Read Documentation:**
   - [Best Practices](BEST_PRACTICES.md)
   - [Common Patterns](COMMON_PATTERNS.md)
   - [Learning Resources](learning/)

4. **Make Changes:**
   - Add new fields to Book entity
   - Create new endpoints
   - Write new tests

5. **Deploy:**
   - Package as JAR: `mvn clean package`
   - Run anywhere: `java -jar target/bookapi-0.0.1-SNAPSHOT.jar`

---

## Quick Reference Commands

```bash
# Build project
mvn clean install

# Run application
mvn spring-boot:run

# Run tests
mvn test

# Generate coverage report
mvn clean test jacoco:report

# Package as JAR
mvn clean package

# Skip tests during build
mvn clean install -DskipTests

# Run specific test
mvn test -Dtest=BookServiceTest

# Clean build artifacts
mvn clean

# Update dependencies
mvn clean install -U
```

---

## Development Workflow

```
1. Clone repository
   ↓
2. Create feature branch (git checkout -b feature/new-feature)
   ↓
3. Make changes
   ↓
4. Run tests (mvn test)
   ↓
5. Commit (git commit -m "Add new feature")
   ↓
6. Push (git push origin feature/new-feature)
   ↓
7. Create Pull Request
```

---

**Need Help?** 

- Check [Troubleshooting](#step-7-troubleshooting)
- Review [Best Practices](BEST_PRACTICES.md)
- Create an issue on GitHub
- Contact: mvferreira@knowmadmood.com

---

**Ready to code!** 🚀
