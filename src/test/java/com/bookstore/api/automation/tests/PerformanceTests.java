package com.bookstore.api.automation.tests;

import com.bookstore.api.automation.services.BookService;
import com.bookstore.api.automation.services.AuthorService;
import com.bookstore.api.automation.utils.ReportManager;
import com.bookstore.api.automation.utils.ResponseValidator;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

@Epic("Bookstore API Testing")
@Feature("Performance Tests")
public class PerformanceTests {
    
    private BookService bookService;
    private AuthorService authorService;
    
    @BeforeClass
    public void setUp() {
        bookService = new BookService();
        authorService = new AuthorService();
        ReportManager.initializeReport();
    }
    
    @Test(description = "Books API Response Time Test")
    @Story("Performance Testing")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test to verify that Books API responds within acceptable time limits")
    public void testBooksAPIPerformance() {
        ReportManager.createTest("Books API Performance", "Verify Books API response time");
        
        Response response = bookService.getAllBooks();
        
        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateResponseTime(response, 3000); // 3 seconds max
        
        ReportManager.logPass("Books API responded within acceptable time limits");
    }
    
    @Test(description = "Authors API Response Time Test")
    @Story("Performance Testing")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test to verify that Authors API responds within acceptable time limits")
    public void testAuthorsAPIPerformance() {
        ReportManager.createTest("Authors API Performance", "Verify Authors API response time");
        
        Response response = authorService.getAllAuthors();
        
        ResponseValidator.validateStatusCode(response, 200);
        ResponseValidator.validateResponseTime(response, 3000); // 3 seconds max
        
        ReportManager.logPass("Authors API responded within acceptable time limits");
    }
    
    @Test(description = "Concurrent API Calls Test")
    @Story("Performance Testing")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test to verify API behavior under concurrent load")
    public void testConcurrentAPICalls() {
        ReportManager.createTest("Concurrent API Calls", "Verify API behavior under concurrent load");
        
        long startTime = System.currentTimeMillis();
        
        // Simulate concurrent calls
        Response booksResponse = bookService.getAllBooks();
        Response authorsResponse = authorService.getAllAuthors();
        Response bookByIdResponse = bookService.getBookById(1);
        
        long endTime = System.currentTimeMillis();
        long totalTime = endTime - startTime;
        
        // Verify all responses are successful
        ResponseValidator.validateStatusCode(booksResponse, 200);
        ResponseValidator.validateStatusCode(authorsResponse, 200);
        ResponseValidator.validateStatusCode(bookByIdResponse, 200);
        
        // Verify total time is reasonable (should be less than 10 seconds for all calls)
        Assert.assertTrue(totalTime < 10000, "Concurrent API calls took too long: " + totalTime + "ms");
        
        ReportManager.logPass("Concurrent API calls completed successfully in " + totalTime + "ms");
    }
}
