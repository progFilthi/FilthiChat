package com.progfilthi.filthichat.controllers;

import com.progfilthi.filthichat.models.dtos.UserLoginDto;
import com.progfilthi.filthichat.models.dtos.UserRegisterDto;
import com.progfilthi.filthichat.models.dtos.UserResponseDto;
import com.progfilthi.filthichat.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> registerUser(@Valid @RequestBody UserRegisterDto dto){
        UserResponseDto response = userService.registerUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> loginUser(@Valid @RequestBody UserLoginDto dto){
        UserResponseDto response = userService.loginUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
