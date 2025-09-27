@echo off
REM Bookstore API Test Runner Script for Windows

echo 🚀 Starting Bookstore API Test Automation...

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Java is not installed. Please install Java 11 or higher.
    exit /b 1
)

REM Check if Maven is installed
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Maven is not installed. Please install Maven 3.6 or higher.
    exit /b 1
)

REM Create reports directory
if not exist reports mkdir reports
if not exist allure-results mkdir allure-results

echo 📋 Running tests...

REM Run tests
mvn clean test

REM Check if tests passed
if %errorlevel% equ 0 (
    echo ✅ Tests completed successfully!
    
    REM Generate Allure report
    echo 📊 Generating Allure report...
    mvn allure:report
    
    REM Generate ExtentReports
    echo 📈 Generating ExtentReports...
    start mvn allure:serve
    
    echo 🎉 Test execution completed successfully!
    echo 📊 Reports are available in the 'reports' directory
    echo 🌐 Allure report is being served at http://localhost:8080
    
) else (
    echo ❌ Tests failed. Please check the logs for details.
    exit /b 1
)
