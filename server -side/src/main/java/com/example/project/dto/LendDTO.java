package com.example.project.dto;


import com.example.project.model.Users;
import com.fasterxml.jackson.annotation.JsonCreator;

import java.time.LocalDate;

public record LendDTO(Long id, LocalDate lendingDate, LocalDate returnDate, String title, String userName) {

}