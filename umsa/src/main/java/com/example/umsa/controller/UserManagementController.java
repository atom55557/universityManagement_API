package com.example.umsa.controller;

import com.example.umsa.dto.UserResponse;
import com.example.umsa.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserManagementController {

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

}
