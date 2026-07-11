package com.example.umsa.controller;

import com.example.umsa.dto.DepartmentCreateRequest;
import com.example.umsa.dto.DepartmentFacultyResponse;
import com.example.umsa.dto.DepartmentResponse;
import com.example.umsa.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/department")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<List<DepartmentResponse>> getAllDepartments(){
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    @PostMapping
    public ResponseEntity<DepartmentResponse> createDepartment(@Valid @RequestBody DepartmentCreateRequest request){
        return ResponseEntity.ok(departmentService.createDepartment(request));
    }

    @GetMapping("/{facultyName}")
    public ResponseEntity<List<DepartmentFacultyResponse>> getDepartmentsByFaculty(@PathVariable String facultyName){
        return ResponseEntity.ok(departmentService.getDepartmentsByFaculty(facultyName));
    }
}
