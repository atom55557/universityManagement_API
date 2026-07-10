package com.example.umsa.controller;

import com.example.umsa.dto.DepartmentCreateRequest;
import com.example.umsa.dto.DepartmentFacultyResponse;
import com.example.umsa.dto.DepartmentResponse;
import com.example.umsa.service.DepartmentService;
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
    ResponseEntity<List<DepartmentResponse>> getAllDepartments(){
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    @PostMapping
    ResponseEntity<DepartmentResponse> createDepartment(@RequestBody DepartmentCreateRequest request){
        return ResponseEntity.ok(departmentService.createDepartment(request));
    }

    @GetMapping("/{facultyName}")
    ResponseEntity<List<DepartmentFacultyResponse>> getDepartmentsByFaculty(@PathVariable String facultyName){
        return ResponseEntity.ok(departmentService.getDepartmentsByFaculty(facultyName));
    }
}
