package com.example.project.service;

import com.example.project.model.Lend;
import com.example.project.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LendRepository extends JpaRepository<Lend, Long> {
    List<Lend> findByUserId(Long UserId);

      Lend findByBookId(long id);

    java.util.List<Lend> id(Long id);
}
