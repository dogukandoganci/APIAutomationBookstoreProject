# Bookstore API Automation Testing Framework

This project provides a comprehensive API automation testing framework for the Bookstore RESTful API using Java, TestNG, RestAssured, and Allure reporting.

## Features

- **Complete API Coverage**: Tests for both Books and Authors APIs
- **Happy Path & Edge Cases**: Comprehensive test coverage including error scenarios
- **Multiple Reporting**: Allure reports and ExtentReports
- **CI/CD Integration**: GitHub Actions and Jenkins pipeline support
- **Data-Driven Testing**: Faker library for generating test data
- **Clean Architecture**: SOLID principles and maintainable code structure

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Git

## Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd bookstore-api-automation
   ```

2. **Build the project**
   ```bash
   mvn clean compile
   ```

3. **Run tests**
   ```bash
   mvn test
   ```

## Test Structure

### API Endpoints Covered

#### Books API
- `GET /api/v1/Books` - Retrieve all books
- `GET /api/v1/Books/{id}` - Retrieve specific book
- `POST /api/v1/Books` - Create new book
- `PUT /api/v1/Books/{id}` - Update existing book
- `DELETE /api/v1/Books/{id}` - Delete book

#### Authors API
- `GET /api/v1/Authors` - Retrieve all authors
- `GET /api/v1/Authors/{id}` - Retrieve specific author
- `POST /api/v1/Authors` - Create new author
- `PUT /api/v1/Authors/{id}` - Update existing author
- `DELETE /api/v1/Authors/{id}` - Delete author

### Test Categories

1. **Happy Path Tests**
   - Valid API calls with expected responses
   - CRUD operations for both Books and Authors

2. **Edge Case Tests**
   - Invalid IDs and data validation
   - Non-existent resource handling
   - Error response validation

## Project Structure

```
src/
├── main/java/com/bookstore/api/automation/
└── test/
    ├── java/com/bookstore/api/automation/
    │   ├── config/           # Configuration management
    │   ├── listeners/        # TestNG listeners
    │   ├── models/          # Data models (Book, Author)
    │   ├── services/        # API service classes
    │   ├── tests/           # Test classes
    │   └── utils/           # Utility classes
    └── resources/
        ├── config.properties
        └── schemas/         # JSON schema files
target/
├── allure-results/         # Allure test results
└── site/allure-maven-plue-maven-plugin/  # Allure HTML report
test-output/                # TestNG HTML reports
```

## Running Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Test Classes
```bash
# Run only Books API tests
mvn test -Dtest=BookAPITests

# Run only Authors API tests
mvn test -Dtest=AuthorAPITests
```

### Run with TestNG XML
```bash
mvn test -DsuiteXmlFile=testng.xml
```

## Reporting

### Allure Reports
1. **Generate Allure Report**
   ```bash
   mvn allure:report
   ```

2. **Serve Allure Report**
   ```bash
   mvn allure:serve
   ```

3. **View Report**
   - Open browser and navigate to `http://localhost:8080`

### TestNG Reports
- Reports are automatically generated in the `test-output/` directory
- HTML reports with detailed test execution information
- Open `test-output/index.html` in your browser to view the report

### Allure Reports
- Allure results are generated in the `target/allure-results/` directory
- Generate HTML report: `mvn allure:report`
- View report: `mvn allure:serve`

## Configuration

### Environment Configuration
Edit `src/test/resources/config.properties`:

```properties
# API Configuration
base.url=https://fakerestapi.azurewebsites.net
timeout=30
retry.count=3

# Reporting Configuration
testng.report.path=test-output
allure.results=target/allure-results
```

### TestNG Configuration
Modify `testng.xml` to customize test execution:

```xml
<suite name="Bookstore API Test Suite">
    <test name="Books API Tests">
        <classes>
            <class name="com.bookstore.api.automation.tests.BookAPITests"/>
        </classes>
    </test>
</suite>
```

## CI/CD Integration

### GitHub Actions
The project includes a GitHub Actions workflow (`.github/workflows/api-tests.yml`) that:
- Runs tests on multiple Java versions
- Generates and publishes Allure reports
- Performs security scanning
- Uploads test artifacts

### Jenkins Pipeline
The `Jenkinsfile` provides:
- Multi-stage pipeline with parallel execution
- Allure report generation
- Security scanning with OWASP
- Email notifications

## Test Data Management

### Test Data Generation
The framework uses JavaFaker for generating realistic test data:

```java
// Generate random book
Book book = TestDataGenerator.generateRandomBook();

// Generate random author
Author author = TestDataGenerator.generateRandomAuthor();
```


