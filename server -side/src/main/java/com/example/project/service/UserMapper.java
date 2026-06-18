package com.example.project.service;

import com.example.project.dto.LendDTO;
import com.example.project.dto.UserDTO;
import com.example.project.model.Lend;
import com.example.project.model.Users;
import org.apache.catalina.User;
import org.mapstruct.Mapper;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;
@Mapper(componentModel = "spring")
public interface UserMapper {



    UserDTO toDTO(Users u);

    List<UserDTO> UserToDTO(List<Users> u);

    Users DTOToUser(UserDTO UserDTO);
}
