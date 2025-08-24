package com.example.sewacam.controller;

import com.example.sewacam.dto.UserLoginDTO;
import com.example.sewacam.dto.UserRegisterDTO;
import com.example.sewacam.model.User;
import com.example.sewacam.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody UserRegisterDTO registerDto) {
        try {
            User registeredUser = authService.registerUser(registerDto);
            return new ResponseEntity<>(registeredUser, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody UserLoginDTO loginDto) {
        Optional<User> userOptional = authService.authenticate(loginDto);
        if (userOptional.isPresent()) {
            // Dalam aplikasi nyata, kembalikan token JWT di sini
            return new ResponseEntity<>("Login successful for user: " + userOptional.get().getUsername(),
                    HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Invalid credentials", HttpStatus.UNAUTHORIZED);
        }
    }
}