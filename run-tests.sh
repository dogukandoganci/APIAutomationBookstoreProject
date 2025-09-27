#!/bin/bash

# Bookstore API Test Runner Script

echo "🚀 Starting Bookstore API Test Automation..."

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "❌ Java is not installed. Please install Java 11 or higher."
    exit 1
fi

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "❌ Maven is not installed. Please install Maven 3.6 or higher."
    exit 1
fi

# Create reports directory
mkdir -p reports
mkdir -p allure-results

echo "📋 Running tests..."

# Run tests
mvn clean test

# Check if tests passed
if [ $? -eq 0 ]; then
    echo "✅ Tests completed successfully!"
    
    # Generate Allure report
    echo "📊 Generating Allure report..."
    mvn allure:report
    
    # Generate ExtentReports
    echo "📈 Generating ExtentReports..."
    mvn allure:serve &
    
    echo "🎉 Test execution completed successfully!"
    echo "📊 Reports are available in the 'reports' directory"
    echo "🌐 Allure report is being served at http://localhost:8080"
    
else
    echo "❌ Tests failed. Please check the logs for details."
    exit 1
fi
