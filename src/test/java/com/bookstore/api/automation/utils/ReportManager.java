package com.bookstore.api.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.bookstore.api.automation.config.ConfigManager;
import io.restassured.response.Response;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReportManager {
    private static ExtentReports extent;
    private static ExtentTest test;
    private static final String REPORT_DIR = "reports";
    private static final String REPORT_NAME = "Bookstore_API_Test_Report";
    
    public static void initializeReport() {
        if (extent == null) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String reportPath = REPORT_DIR + File.separator + REPORT_NAME + "_" + timestamp + ".html";
            
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setDocumentTitle("Bookstore API Test Report");
            sparkReporter.config().setReportName("API Automation Test Results");
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
            
            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Environment", "Test");
            extent.setSystemInfo("Base URL", ConfigManager.getInstance().getBaseUrl());
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("OS", System.getProperty("os.name"));
        }
    }
    
    public static void createTest(String testName, String description) {
        test = extent.createTest(testName, description);
    }
    
    public static void logInfo(String message) {
        if (test != null) {
            test.log(Status.INFO, message);
        }
    }
    
    public static void logPass(String message) {
        if (test != null) {
            test.log(Status.PASS, message);
        }
    }
    
    public static void logFail(String message) {
        if (test != null) {
            test.log(Status.FAIL, message);
        }
    }
    
    public static void logSkip(String message) {
        if (test != null) {
            test.log(Status.SKIP, message);
        }
    }
    
    public static void logError(String message) {
        if (test != null) {
            test.log(Status.FAIL, message);
        }
        System.err.println("ERROR: " + message);
    }
    
    public static void logRequest(String method, String endpoint, String requestBody) {
        if (test != null) {
            test.log(Status.INFO, "Request Method: " + method);
            test.log(Status.INFO, "Request Endpoint: " + endpoint);
            if (requestBody != null && !requestBody.isEmpty()) {
                test.log(Status.INFO, "Request Body: " + requestBody);
            }
        }
    }
    
    public static void logResponse(Response response) {
        if (test != null) {
            test.log(Status.INFO, "Response Status Code: " + response.getStatusCode());
            test.log(Status.INFO, "Response Time: " + response.getTime() + "ms");
            test.log(Status.INFO, "Response Body: " + response.getBody().asString());
        }
    }
    
    public static void addScreenshot(String base64Screenshot) {
        if (test != null) {
            test.addScreenCaptureFromBase64String(base64Screenshot);
        }
    }
    
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
    
    public static ExtentTest getCurrentTest() {
        return test;
    }
}
