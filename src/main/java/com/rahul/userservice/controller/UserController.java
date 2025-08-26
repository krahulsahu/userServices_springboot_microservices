package com.rahul.userservice.controller;

import com.rahul.userservice.dto.LoginRequest;
import com.rahul.userservice.dto.RegisterRequest;
import com.rahul.userservice.model.User;
import com.rahul.userservice.repository.UserRepository;
import com.rahul.userservice.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.Generated;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor

public class UserController {
    private final UserService userService;
    private final UserRepository userRepository;



    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest request){
        String response = userService.registerUser(request);
        return ResponseEntity.ok(response);
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request){
        String token = userService.loginUser(request);
        return ResponseEntity.ok(token);
    }
    @GetMapping("/me")
    public ResponseEntity<String> getProfile(HttpServletRequest request) {
        String username = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok("Hello " + username + ", this is your profile!");
    }


}
