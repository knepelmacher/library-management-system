package com.example.project.dto;


public record UserDTO (Long id, String userName, String password, String tz, String firstName, String lastName, String phoneNumber, String mail, boolean status) {
      }