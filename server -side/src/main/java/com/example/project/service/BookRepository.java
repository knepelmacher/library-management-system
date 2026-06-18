package com.example.project.service;

import com.example.project.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
  List<Book> findBooksByTitleContains (String title);
}
