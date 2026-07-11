package com.example.umsa.controller;

import com.example.umsa.dto.InstructorRegisterRequest;
import com.example.umsa.dto.InstructorResponse;
import com.example.umsa.dto.InstructorShortResponse;
import com.example.umsa.service.InstructorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/api/instructor")
@RequiredArgsConstructor
public class InstructorController {

    private final InstructorService instructorService;

    @GetMapping
    public ResponseEntity<List<InstructorResponse>> getAllInstructors(){
        return ResponseEntity.ok(instructorService.getAllInstructors());
    }

    @PostMapping
    public ResponseEntity<InstructorResponse> createInstructor(@Valid @RequestBody InstructorRegisterRequest request) throws AccessDeniedException {
        return ResponseEntity.ok(instructorService.createInstructor(request));
    }

    @GetMapping("/profile")
    public ResponseEntity<InstructorResponse> instructorGetMyDetails(){
        return ResponseEntity.ok(instructorService.getMyDetails());
    }

    @GetMapping("/department")
    public ResponseEntity<List<InstructorShortResponse>> getDepartmentInstructors(@RequestParam String departmentName){
        return ResponseEntity.ok(instructorService.getDepartmentInstructors(departmentName));
    }

}
