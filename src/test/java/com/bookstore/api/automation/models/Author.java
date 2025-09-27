package com.bookstore.api.automation.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Author {
    @JsonProperty("id")
    private int id;
    
    @JsonProperty("idBook")
    private int idBook;
    
    @JsonProperty("firstName")
    private String firstName;
    
    @JsonProperty("lastName")
    private String lastName;
    
    // Default constructor
    public Author() {}
    
    // Constructor with all fields
    public Author(int id, int idBook, String firstName, String lastName) {
        this.id = id;
        this.idBook = idBook;
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getIdBook() {
        return idBook;
    }
    
    public void setIdBook(int idBook) {
        this.idBook = idBook;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    @Override
    public String toString() {
        return "Author{" +
                "id=" + id +
                ", idBook=" + idBook +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Author author = (Author) obj;
        return id == author.id &&
                idBook == author.idBook &&
                java.util.Objects.equals(firstName, author.firstName) &&
                java.util.Objects.equals(lastName, author.lastName);
    }
    
    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, idBook, firstName, lastName);
    }
}
