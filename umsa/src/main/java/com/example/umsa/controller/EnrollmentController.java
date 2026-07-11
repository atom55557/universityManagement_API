package com.example.umsa.controller;

import com.example.umsa.dto.EnrollmentCreateRequest;
import com.example.umsa.dto.EnrollmentResponse;
import com.example.umsa.dto.EnrollmentStudentResponse;
import com.example.umsa.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/api/enrollment")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @GetMapping
    ResponseEntity<List<EnrollmentResponse>> getAllEnrollments() throws AccessDeniedException {
        return ResponseEntity.ok(enrollmentService.getAllEnrollments());
    }

    @PostMapping("/admin")
    ResponseEntity<EnrollmentResponse> createEnrollment(@RequestBody EnrollmentCreateRequest request) throws AccessDeniedException{
        return ResponseEntity.ok(enrollmentService.createEnrollment(request));
    }

    @PostMapping("/student")
    ResponseEntity<EnrollmentResponse> studentCreateEnrollment(@RequestParam String courseCode){
        return ResponseEntity.ok(enrollmentService.studentCreateEnrollment(courseCode));
    }

    @DeleteMapping("/student")
    ResponseEntity<String> studentDeleteEnrollment(@RequestParam String courseCode){
        try{
            enrollmentService.studentDeleteEnrollment(courseCode);
            return ResponseEntity.ok("İşlem başarıyla tamamlandı.");
        }catch (RuntimeException e) {
            return   ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/student")
    ResponseEntity<List<EnrollmentStudentResponse>> studentGetMyEnrollments(){
        return ResponseEntity.ok(enrollmentService.studentGetMyEnrollments());
    }

}
