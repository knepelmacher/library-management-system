package com.example.project.service;

import com.example.project.dto.CommentDTO;
import com.example.project.dto.LendDTO;
import com.example.project.model.Comment;
import com.example.project.model.Lend;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
@Mapper(componentModel = "spring")
public interface LendMapper {
    @Mapping(source = "book.title",target = "title")
    @Mapping(source = "user.lastName",target = "userName")
    LendDTO toDTO(Lend l);

    List<LendDTO> LendToDTO(List<Lend> l);
    Lend DTOToLend(LendDTO LendDTO);
}

