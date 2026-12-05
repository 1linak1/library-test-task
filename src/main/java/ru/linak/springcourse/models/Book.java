package ru.linak.springcourse.models;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class Book {
    private int id;
    @NotEmpty(message = "Book name must be not empty")
    @Size(min = 1, max = 100, message = "Book name must be between 1 and 100 characters")
    private String name;
    @NotEmpty(message = "Author name must be not empty")
    @Size(min = 1, max = 100, message = "Author name must be between 1 and 100 characters")
    private String author;
    @Positive(message = "Book year must be greater than zero")
    private int year;
    private Integer personId;


    public Book(int year, String author, String name, int id, Integer personId) {
        this.year = year;
        this.author = author;
        this.name = name;
        this.id = id;
        this.personId = personId;
    }

    public Integer getPersonId() {
        return personId;
    }

    public void setPersonId(Integer personId) {
        this.personId = personId;
    }

    public Book() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
