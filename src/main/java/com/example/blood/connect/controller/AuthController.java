package com.example.blood.connect.controller;

import com.example.blood.connect.dto.LoginRequest;
import com.example.blood.connect.dto.RegisterRequest;
import com.example.blood.connect.service.UserService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/auth")
public class AuthController {
private final UserService service;

public AuthController(UserService service){
 this.service = service;
}

@PostMapping("/register")
@ResponseStatus(HttpStatus.CREATED)
public String register(@Valid @RequestBody RegisterRequest request) {
    
 service.register(request);
return "You are Registered!"; 
}

@PostMapping("/login")
public String login(@Valid @RequestBody LoginRequest request) {
    service.login(request);
    
    return "You are LOGGED IN!";
}



}


