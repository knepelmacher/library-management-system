package com.example.project.service;

import com.example.project.dto.BookDTO;
import com.example.project.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper (componentModel = "spring")
public interface BookMapper {

    BookDTO toDTO(Book b);

    List<BookDTO> BookToDTO(List<Book> b);

    Book DTOToBook(BookDTO BookDTO);
}
