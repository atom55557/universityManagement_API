package com.example.umsa.controller;

import com.example.umsa.dto.FacultyCreateRequest;
import com.example.umsa.dto.FacultyResponse;
import com.example.umsa.service.FacultyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faculty")
@RequiredArgsConstructor
public class FacultyController {

    private final FacultyService facultyService;

    @GetMapping
    ResponseEntity<List<FacultyResponse>> getAllFaculties(){
        return ResponseEntity.ok(facultyService.getAllFaculties());
    }

    @PostMapping
    ResponseEntity<FacultyResponse> createFaculty(@RequestBody FacultyCreateRequest request){
        return ResponseEntity.ok(facultyService.createFaculty(request));
    }
}
