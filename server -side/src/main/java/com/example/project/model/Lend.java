package com.example.project.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import org.hibernate.type.descriptor.java.DateJavaType;
import org.hibernate.type.descriptor.java.LocalDateJavaType;
import java.time.LocalDate;


@Entity
public class Lend {
    @Id
    @GeneratedValue
    private long id;
    private LocalDate lendingDate;
    private LocalDate returnDate;
    @ManyToOne
    private Book book;
    @ManyToOne
    private Users user;
    public void setId(Long id) {
        this.id = id;
    }
    @JsonCreator
    public Lend() {
    }

    public Lend(Long id, LocalDate lendingDate, LocalDate returnDate, Book book, Users user) {
        this.id = id;
        this.lendingDate = lendingDate;
        this.returnDate = returnDate;
        this.book = book;
        this.user = user;
    }

    public LocalDate getLendingDate() {
        return lendingDate;
    }

    public void setLendingDate(LocalDate lendingDate) {
        this.lendingDate = lendingDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public Long getId() {
        return id;
    }
}
