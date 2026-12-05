package ru.linak.springcourse.models;

import jakarta.validation.constraints.*;

public class Person {
    @NotEmpty(message = "Person name must be not empty")
    @Size(min = 2, max = 30, message = "Person name must be between 2 and 30 characters")
    @Pattern(regexp = "[А-ЯЁ][а-яё]+\\s[А-ЯЁ][а-яё]+\\s[А-ЯЁ][а-яё]+", message = "Введите ФИО в виде Фамилия Имя Отчество")
    private String name;
    private int id;
    @Min(value = 1, message = "Person age must be more than zero")
    private int age;

    public Person(String name, int id, int age) {
        this.name = name;
        this.id = id;
        this.age = age;
    }

    public Person() {
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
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
}
