package com.example.blood.connect.service;

import com.example.blood.connect.dto.LoginRequest;
import com.example.blood.connect.dto.RegisterRequest;
import com.example.blood.connect.model.User;
import com.example.blood.connect.repository.UserRepository;
import org.springframework.http.HttpStatus;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;




@Service
public class UserService {
   private final UserRepository repository;
   private final PasswordEncoder passwordEncoder;

  public UserService(UserRepository repository, PasswordEncoder passwordEncoder){
   this.repository = repository;
   this.passwordEncoder = passwordEncoder;
  }


  public void register(RegisterRequest request){
        if(repository.findByEmail(request.getEmail()).isPresent()){
          throw new ResponseStatusException(HttpStatus.CONFLICT, "Email Already Exist");
        } 

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));

        repository.save(user);
   
  }

  public void login(LoginRequest request) {
  User user = repository.findByEmail(request.getEmail())
      .orElseThrow(() -> new ResponseStatusException(
          HttpStatus.UNAUTHORIZED, "Invalid email or password"));

  if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
    throw new ResponseStatusException(
        HttpStatus.UNAUTHORIZED, "Invalid email or password");
  }
}
}
