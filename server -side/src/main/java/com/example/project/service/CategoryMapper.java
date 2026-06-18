package com.example.project.service;

import com.example.project.dto.BookDTO;
import com.example.project.dto.CategoryDTO;
import com.example.project.model.Book;
import com.example.project.model.Category;
import org.mapstruct.Mapping;

import java.util.List;

public interface CategoryMapper {


    CategoryDTO toDTO(Category c);

        List<CategoryDTO> CategoryToDTO(List<Category> c);

    Category DTOToCategory(CategoryDTO CategoryDTO);
    }

