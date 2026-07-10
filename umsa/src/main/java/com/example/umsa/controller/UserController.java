package com.example.umsa.controller;

import com.example.umsa.dto.AuthRequest;
import com.example.umsa.dto.AuthResponse;
import com.example.umsa.dto.RegisterRequest;
import com.example.umsa.dto.UserResponse;
import com.example.umsa.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/auth")
@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PatchMapping
    public ResponseEntity<String> changePassword(@RequestParam String password) {
        try {
            userService.changePassword(password);
            return ResponseEntity.ok("Password change successfully");
        } catch (RuntimeException e) {
            return   ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request){
        return ResponseEntity.ok(userService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request){
        return ResponseEntity.ok(userService.login(request));
    }
}
