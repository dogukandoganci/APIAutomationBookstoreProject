package com.bookstore.api.automation.services;

import com.bookstore.api.automation.config.ConfigManager;
import com.bookstore.api.automation.models.Book;
import com.bookstore.api.automation.utils.ReportManager;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BookService {
    private static final String BOOKS_ENDPOINT = "/api/v1/Books";
    private final String baseUrl;
    private final ObjectMapper objectMapper;
    
    public BookService() {
        this.baseUrl = ConfigManager.getInstance().getBaseUrl();
        this.objectMapper = new ObjectMapper();
        this.objectMapper.setPropertyNamingStrategy(PropertyNamingStrategies.UPPER_CAMEL_CASE);
    }
    
    private RequestSpecification getRequestSpec() {
        return RestAssured.given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .log().all();
    }
    
    public Response getAllBooks() {
        ReportManager.logInfo("Getting all books");
        Response response = getRequestSpec()
                .when()
                .get(BOOKS_ENDPOINT)
                .then()
                .log().all()
                .extract().response();
        
        ReportManager.logResponse(response);
        return response;
    }
    
    public Response getBookById(int id) {
        ReportManager.logInfo("Getting book with ID: " + id);
        Response response = getRequestSpec()
                .when()
                .get(BOOKS_ENDPOINT + "/" + id)
                .then()
                .log().all()
                .extract().response();
        
        ReportManager.logResponse(response);
        return response;
    }
    
    public Response createBook(Book book) {
        ReportManager.logInfo("Creating new book: " + book.getTitle());
        ReportManager.logRequest("POST", BOOKS_ENDPOINT, book.toString());
        
        try {
            String jsonBody = objectMapper.writeValueAsString(book);
            ReportManager.logInfo("Request body: " + jsonBody);
            
            Response response = getRequestSpec()
                    .body(jsonBody)
                    .when()
                    .post(BOOKS_ENDPOINT)
                    .then()
                    .log().all()
                    .extract().response();
            
            ReportManager.logResponse(response);
            return response;
        } catch (Exception e) {
            ReportManager.logError("Error creating book: " + e.getMessage());
            throw new RuntimeException("Failed to create book", e);
        }
    }
    
    public Response updateBook(int id, Book book) {
        ReportManager.logInfo("Updating book with ID: " + id);
        ReportManager.logRequest("PUT", BOOKS_ENDPOINT + "/" + id, book.toString());
        
        try {
            String jsonBody = objectMapper.writeValueAsString(book);
            ReportManager.logInfo("Request body: " + jsonBody);
            
            Response response = getRequestSpec()
                    .body(jsonBody)
                    .when()
                    .put(BOOKS_ENDPOINT + "/" + id)
                    .then()
                    .log().all()
                    .extract().response();
            
            ReportManager.logResponse(response);
            return response;
        } catch (Exception e) {
            ReportManager.logError("Error updating book: " + e.getMessage());
            throw new RuntimeException("Failed to update book", e);
        }
    }
    
    public Response deleteBook(int id) {
        ReportManager.logInfo("Deleting book with ID: " + id);
        ReportManager.logRequest("DELETE", BOOKS_ENDPOINT + "/" + id, null);
        
        Response response = getRequestSpec()
                .when()
                .delete(BOOKS_ENDPOINT + "/" + id)
                .then()
                .log().all()
                .extract().response();
        
        ReportManager.logResponse(response);
        return response;
    }
    
    public Response getBooksWithInvalidId() {
        ReportManager.logInfo("Getting book with invalid ID");
        Response response = getRequestSpec()
                .when()
                .get(BOOKS_ENDPOINT + "/invalid")
                .then()
                .log().all()
                .extract().response();
        
        ReportManager.logResponse(response);
        return response;
    }
    
    public Response createBookWithInvalidData(Book invalidBook) {
        ReportManager.logInfo("Creating book with invalid data");
        ReportManager.logRequest("POST", BOOKS_ENDPOINT, invalidBook.toString());
        
        Response response = getRequestSpec()
                .body(invalidBook)
                .when()
                .post(BOOKS_ENDPOINT)
                .then()
                .log().all()
                .extract().response();
        
        ReportManager.logResponse(response);
        return response;
    }
}
