package com.example.umsa.controller;

import com.example.umsa.dto.StudentRegisterRequest;
import com.example.umsa.dto.StudentResponse;
import com.example.umsa.dto.StudentShortResponse;
import com.example.umsa.service.StudentService;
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
    ResponseEntity<List<StudentResponse>> getAllStudents() throws AccessDeniedException{
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/profile")
    ResponseEntity<StudentResponse> studentGetMyDetails(){
        return ResponseEntity.ok(studentService.getMyDetails());
    }

    @PostMapping("/add")
    ResponseEntity<StudentResponse> createStudent(@RequestBody StudentRegisterRequest request) throws AccessDeniedException {
        return ResponseEntity.ok(studentService.createStudent(request));
    }

    @GetMapping("/department")
    ResponseEntity<List<StudentShortResponse>> getStudentsByDepartment(@RequestParam String departmentName) throws  AccessDeniedException{
        return ResponseEntity.ok(studentService.getDepartmentStudents(departmentName));
    }



}
