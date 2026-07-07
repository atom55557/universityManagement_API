package com.example.umsa.mapper;


import com.example.umsa.dto.CourseResponse;
import com.example.umsa.dto.InstructorResponse;
import com.example.umsa.entity.Instructor;

import java.util.List;
import java.util.stream.Collectors;

public class InstructorMapper {

    public static InstructorResponse instructorToResponse(Instructor instructor){

        InstructorResponse response = new InstructorResponse();
        response.setEmail(instructor.getUser().getEmail());
        response.setAcademicTitle(instructor.getAcademicTitle());
        response.setDepartmentName(instructor.getDepartment().getDepartmentName());
        List<CourseResponse> courses = instructor.getCourses().stream()
                .map(course -> new CourseResponse(course.getCourseName(), course.getCourseCode()))
                .collect(Collectors.toList());
        response.setCourses(courses);

        return response;
    }
}
