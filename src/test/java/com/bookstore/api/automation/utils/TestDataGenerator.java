package com.bookstore.api.automation.utils;

import com.bookstore.api.automation.models.Author;
import com.bookstore.api.automation.models.Book;
import com.github.javafaker.Faker;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class TestDataGenerator {
    private static final Faker faker = new Faker();
    private static final Random random = new Random();
    
    public static Book generateRandomBook() {
        Book book = new Book();
        book.setTitle(faker.book().title());
        book.setDescription(faker.lorem().sentence(10, 20));
        book.setPageCount(random.nextInt(100, 1000));
        book.setExcerpt(faker.lorem().paragraph(2));
        book.setPublishDate(generateRandomDate());
        return book;
    }
    
    public static Book generateRandomBookWithId(int id) {
        Book book = generateRandomBook();
        book.setId(id);
        return book;
    }
    
    public static Author generateRandomAuthor() {
        Author author = new Author();
        author.setFirstName(faker.name().firstName());
        author.setLastName(faker.name().lastName());
        author.setIdBook(random.nextInt(1, 100));
        return author;
    }
    
    public static Author generateRandomAuthorWithId(int id) {
        Author author = generateRandomAuthor();
        author.setId(id);
        return author;
    }
    
    public static Author generateAuthorForBook(int bookId) {
        Author author = generateRandomAuthor();
        author.setIdBook(bookId);
        return author;
    }
    
    public static Book generateInvalidBook() {
        Book book = new Book();
        // Set invalid data
        book.setTitle(""); // Empty title
        book.setDescription(null); // Null description
        book.setPageCount(-1); // Negative page count
        book.setExcerpt(""); // Empty excerpt
        book.setPublishDate("invalid-date"); // Invalid date format
        return book;
    }
    
    public static Author generateInvalidAuthor() {
        Author author = new Author();
        // Set invalid data
        author.setFirstName(""); // Empty first name
        author.setLastName(null); // Null last name
        author.setIdBook(-1); // Negative book ID
        return author;
    }
    
    private static String generateRandomDate() {
        LocalDate startDate = LocalDate.of(1900, 1, 1);
        LocalDate endDate = LocalDate.now();
        long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate);
        LocalDate randomDate = startDate.plusDays(random.nextInt((int) daysBetween));
        
        // Convert to LocalDateTime with random time
        LocalDateTime randomDateTime = randomDate.atTime(
            random.nextInt(24), // Random hour (0-23)
            random.nextInt(60), // Random minute (0-59)
            random.nextInt(60)  // Random second (0-59)
        );
        
        return randomDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'"));
    }
    
    public static String generateRandomString(int length) {
        return faker.lorem().characters(length);
    }
    
    public static int generateRandomId() {
        return random.nextInt(1, 1000);
    }
    
    public static String generateRandomEmail() {
        return faker.internet().emailAddress();
    }
    
    public static String generateRandomPhoneNumber() {
        return faker.phoneNumber().phoneNumber();
    }
}
