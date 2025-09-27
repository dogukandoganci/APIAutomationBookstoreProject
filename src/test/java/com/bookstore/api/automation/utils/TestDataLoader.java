package com.bookstore.api.automation.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.bookstore.api.automation.models.Book;
import com.bookstore.api.automation.models.Author;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class TestDataLoader {
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    public static List<Book> loadBooksFromJson(String filePath) throws IOException {
        return objectMapper.readValue(new File(filePath), new TypeReference<List<Book>>() {});
    }
    
    public static List<Author> loadAuthorsFromJson(String filePath) throws IOException {
        return objectMapper.readValue(new File(filePath), new TypeReference<List<Author>>() {});
    }
    
    public static Book loadBookById(String filePath, int id) throws IOException {
        List<Book> books = loadBooksFromJson(filePath);
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }
    
    public static Author loadAuthorById(String filePath, int id) throws IOException {
        List<Author> authors = loadAuthorsFromJson(filePath);
        return authors.stream()
                .filter(author -> author.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
