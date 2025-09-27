package com.bookstore.api.automation.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
    private static ConfigManager instance;
    private Properties properties;
    
    private ConfigManager() {
        loadProperties();
    }
    
    public static ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }
    
    private void loadProperties() {
        properties = new Properties();
        try (InputStream input = new FileInputStream("src/test/resources/config.properties")) {
            properties.load(input);
        } catch (IOException e) {
            // Fallback to default values if config file doesn't exist
            setDefaultProperties();
        }
    }
    
    private void setDefaultProperties() {
        properties.setProperty("base.url", "https://fakerestapi.azurewebsites.net");
        properties.setProperty("timeout", "30");
        properties.setProperty("retry.count", "3");
        properties.setProperty("report.path", "reports");
        properties.setProperty("allure.results", "allure-results");
    }
    
    public String getBaseUrl() {
        return properties.getProperty("base.url");
    }
    
    public int getTimeout() {
        return Integer.parseInt(properties.getProperty("timeout"));
    }
    
    public int getRetryCount() {
        return Integer.parseInt(properties.getProperty("retry.count"));
    }
    
    public String getReportPath() {
        return properties.getProperty("report.path");
    }
    
    public String getAllureResultsPath() {
        return properties.getProperty("allure.results");
    }
}
