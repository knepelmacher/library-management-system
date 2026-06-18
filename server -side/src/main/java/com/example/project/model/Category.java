package com.example.project.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Category {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String description;
    private String color;

    @OneToMany (mappedBy = "")
    private List<Book> book;

    public Category(Long id, List<Book> book, String color, String description, String name) {
        this.id = id;
        this.book = book;
        this.color = color;
        this.description = description;
        this.name = name;
    }

    public Category(Long id, String name, String description, String color, List<Book> book) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.color = color;
        this.book = book;
    }

    public List<Book> getBook() {
        return book;
    }

    public void setBook(List<Book> book) {
        this.book = book;
    }

    public Category() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
