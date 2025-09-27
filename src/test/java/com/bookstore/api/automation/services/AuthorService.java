package com.bookstore.api.automation.services;

import com.bookstore.api.automation.config.ConfigManager;
import com.bookstore.api.automation.models.Author;
import com.bookstore.api.automation.utils.ReportManager;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthorService {
    private static final String AUTHORS_ENDPOINT = "/api/v1/Authors";
    private final String baseUrl;
    private final ObjectMapper objectMapper;
    
    public AuthorService() {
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
    
    public Response getAllAuthors() {
        ReportManager.logInfo("Getting all authors");
        Response response = getRequestSpec()
                .when()
                .get(AUTHORS_ENDPOINT)
                .then()
                .log().all()
                .extract().response();
        
        ReportManager.logResponse(response);
        return response;
    }
    
    public Response getAuthorById(int id) {
        ReportManager.logInfo("Getting author with ID: " + id);
        Response response = getRequestSpec()
                .when()
                .get(AUTHORS_ENDPOINT + "/" + id)
                .then()
                .log().all()
                .extract().response();
        
        ReportManager.logResponse(response);
        return response;
    }
    
    public Response createAuthor(Author author) {
        ReportManager.logInfo("Creating new author: " + author.getFirstName() + " " + author.getLastName());
        ReportManager.logRequest("POST", AUTHORS_ENDPOINT, author.toString());
        
        try {
            String jsonBody = objectMapper.writeValueAsString(author);
            ReportManager.logInfo("Request body: " + jsonBody);
            
            Response response = getRequestSpec()
                    .body(jsonBody)
                    .when()
                    .post(AUTHORS_ENDPOINT)
                    .then()
                    .log().all()
                    .extract().response();
            
            ReportManager.logResponse(response);
            return response;
        } catch (Exception e) {
            ReportManager.logError("Error creating author: " + e.getMessage());
            throw new RuntimeException("Failed to create author", e);
        }
    }
    
    public Response updateAuthor(int id, Author author) {
        ReportManager.logInfo("Updating author with ID: " + id);
        ReportManager.logRequest("PUT", AUTHORS_ENDPOINT + "/" + id, author.toString());
        
        try {
            String jsonBody = objectMapper.writeValueAsString(author);
            ReportManager.logInfo("Request body: " + jsonBody);
            
            Response response = getRequestSpec()
                    .body(jsonBody)
                    .when()
                    .put(AUTHORS_ENDPOINT + "/" + id)
                    .then()
                    .log().all()
                    .extract().response();
            
            ReportManager.logResponse(response);
            return response;
        } catch (Exception e) {
            ReportManager.logError("Error updating author: " + e.getMessage());
            throw new RuntimeException("Failed to update author", e);
        }
    }
    
    public Response deleteAuthor(int id) {
        ReportManager.logInfo("Deleting author with ID: " + id);
        ReportManager.logRequest("DELETE", AUTHORS_ENDPOINT + "/" + id, null);
        
        Response response = getRequestSpec()
                .when()
                .delete(AUTHORS_ENDPOINT + "/" + id)
                .then()
                .log().all()
                .extract().response();
        
        ReportManager.logResponse(response);
        return response;
    }
    
    public Response getAuthorWithInvalidId() {
        ReportManager.logInfo("Getting author with invalid ID");
        Response response = getRequestSpec()
                .when()
                .get(AUTHORS_ENDPOINT + "/invalid")
                .then()
                .log().all()
                .extract().response();
        
        ReportManager.logResponse(response);
        return response;
    }
    
    public Response createAuthorWithInvalidData(Author invalidAuthor) {
        ReportManager.logInfo("Creating author with invalid data");
        ReportManager.logRequest("POST", AUTHORS_ENDPOINT, invalidAuthor.toString());
        
        Response response = getRequestSpec()
                .body(invalidAuthor)
                .when()
                .post(AUTHORS_ENDPOINT)
                .then()
                .log().all()
                .extract().response();
        
        ReportManager.logResponse(response);
        return response;
    }
}
