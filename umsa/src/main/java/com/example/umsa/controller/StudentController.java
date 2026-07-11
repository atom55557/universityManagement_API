package com.example.umsa.controller;

import com.example.umsa.dto.StudentRegisterRequest;
import com.example.umsa.dto.StudentResponse;
import com.example.umsa.dto.StudentShortResponse;
import com.example.umsa.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAllStudents() throws AccessDeniedException{
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/profile")
    public ResponseEntity<StudentResponse> studentGetMyDetails(){
        return ResponseEntity.ok(studentService.getMyDetails());
    }

    @PostMapping("/add")
    public ResponseEntity<StudentResponse> createStudent(@Valid @RequestBody StudentRegisterRequest request) throws AccessDeniedException {
        return ResponseEntity.ok(studentService.createStudent(request));
    }

    @GetMapping("/department")
    public ResponseEntity<List<StudentShortResponse>> getStudentsByDepartment(@RequestParam String departmentName) throws  AccessDeniedException{
        return ResponseEntity.ok(studentService.getDepartmentStudents(departmentName));
    }



}
