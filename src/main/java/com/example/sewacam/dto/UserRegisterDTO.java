package com.example.sewacam.dto;

import com.example.sewacam.model.User;
import lombok.Data;

@Data
public class UserRegisterDTO {
    private String username;
    private String email;
    private String password;
    private String phoneNumber;
    private String address;
    private User.Role role;
}
