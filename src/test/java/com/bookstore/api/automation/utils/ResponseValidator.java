package com.bookstore.api.automation.utils;

import io.restassured.response.Response;
import org.testng.Assert;

public class ResponseValidator {
    
    public static void validateStatusCode(Response response, int expectedStatusCode) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode, 
            "Expected status code " + expectedStatusCode + " but got " + response.getStatusCode());
    }
    
    public static void validateResponseTime(Response response, long maxResponseTime) {
        long responseTime = response.getTime();
        Assert.assertTrue(responseTime <= maxResponseTime, 
            "Response time " + responseTime + "ms exceeds maximum allowed time " + maxResponseTime + "ms");
    }
    
    public static void validateContentType(Response response, String expectedContentType) {
        String actualContentType = response.getContentType();
        Assert.assertTrue(actualContentType.contains(expectedContentType), 
            "Expected content type to contain " + expectedContentType + " but got " + actualContentType);
    }
    
    public static void validateResponseNotEmpty(Response response) {
        String responseBody = response.getBody().asString();
        Assert.assertFalse(responseBody.isEmpty(), "Response body should not be empty");
    }
    
    public static void validateJsonSchema(Response response, String schemaPath) {
        try {
            response.then().assertThat().body(matchesJsonSchemaInClasspath(schemaPath));
        } catch (Exception e) {
            Assert.fail("JSON schema validation failed: " + e.getMessage());
        }
    }
    
    public static void validateResponseContainsKey(Response response, String key) {
        String responseBody = response.getBody().asString();
        Assert.assertTrue(responseBody.contains(key), 
            "Response body should contain key: " + key);
    }
    
    public static void validateResponseSize(Response response, int expectedSize) {
        int actualSize = response.jsonPath().getList("$").size();
        Assert.assertEquals(actualSize, expectedSize, 
            "Expected response size " + expectedSize + " but got " + actualSize);
    }
    
    public static void validateErrorResponse(Response response, String expectedErrorMessage) {
        validateStatusCode(response, 400);
        String responseBody = response.getBody().asString();
        Assert.assertTrue(responseBody.contains(expectedErrorMessage), 
            "Error response should contain: " + expectedErrorMessage);
    }
    
    public static void validateNotFoundResponse(Response response) {
        validateStatusCode(response, 404);
    }
    
    public static void validateServerErrorResponse(Response response) {
        validateStatusCode(response, 500);
    }
    
    private static io.restassured.module.jsv.JsonSchemaValidator matchesJsonSchemaInClasspath(String schemaPath) {
        return io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath(schemaPath);
    }
}
