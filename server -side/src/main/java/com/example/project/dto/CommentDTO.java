package com.example.project.dto;


import java.time.LocalDate;

public record CommentDTO (Long id, String content, LocalDate date) {

}