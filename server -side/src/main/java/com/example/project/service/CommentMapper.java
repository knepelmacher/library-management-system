package com.example.project.service;

import com.example.project.dto.CategoryDTO;
import com.example.project.dto.CommentDTO;
import com.example.project.model.Category;
import com.example.project.model.Comment;
import org.mapstruct.Mapper;

import java.util.List;
@Mapper(componentModel = "spring")
public interface CommentMapper {

    CommentDTO toDTO(Comment c);

    List<CommentDTO> CommentToDTO(List<Comment> c);

    Comment DTOToCommenty(CommentDTO CommentDTO);
}


