package com.example.umsa.mapper;


import com.example.umsa.dto.CourseShortResponse;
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
        List<CourseShortResponse> courses = instructor.getCourses().stream()
                .map(course -> new CourseShortResponse(course.getCourseCode(), course.getCourseName()))
                .collect(Collectors.toList());
        response.setCourses(courses);

        return response;
    }
}
