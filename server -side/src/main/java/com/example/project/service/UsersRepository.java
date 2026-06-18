package com.example.project.service;

import com.example.project.model.Book;
import com.example.project.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsersRepository extends JpaRepository<Users, Long> {
    Users findByPasswordAndUserName(String password, String userName);
}
