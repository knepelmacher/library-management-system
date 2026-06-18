package com.example.project.dto;

import com.example.project.model.Category;
import com.example.project.model.Comment;
import com.example.project.model.Lend;
import java.util.List;

public record BookDTO (Long id, String title, String author, String image, String summary, int pageCount) {

}