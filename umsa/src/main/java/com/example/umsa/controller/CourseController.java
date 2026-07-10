package com.example.umsa.controller;

import com.example.umsa.dto.CourseCreateRequest;
import com.example.umsa.dto.CourseShortResponse;
import com.example.umsa.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/api/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping
    ResponseEntity<List<CourseShortResponse>> getAllCourses(){
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @PostMapping
    ResponseEntity<CourseShortResponse> createCourse(@RequestBody CourseCreateRequest request) throws AccessDeniedException {
        return ResponseEntity.ok(courseService.createCourse(request));
    }

    @DeleteMapping
    ResponseEntity<String> deleteCourse(@RequestParam String courseCode) throws AccessDeniedException{
        courseService.deleteCourse(courseCode);
        return ResponseEntity.ok("İşlem başarıyla tamamlandı.");
    }

    @GetMapping("/instructor")
    ResponseEntity<List<CourseShortResponse>> instructorGetMyCourses(){
        return ResponseEntity.ok(courseService.instructorMyCourses());
    }

    @GetMapping("/department")
    ResponseEntity<List<CourseShortResponse>> getCoursesByDepartment(@RequestParam String departmentName){
        return ResponseEntity.ok(courseService.getDepartmentCourses(departmentName));
    }
}
