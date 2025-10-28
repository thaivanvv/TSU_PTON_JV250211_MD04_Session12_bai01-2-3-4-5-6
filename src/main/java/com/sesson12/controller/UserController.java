package com.sesson12.controller;

import com.sesson12.model.dto.request.LoggingDto;
import com.sesson12.model.dto.request.RequestDTO;
import com.sesson12.model.entity.User;
import com.sesson12.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody LoggingDto user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody RequestDTO user) {
        return userService.login(user);
    }
}
