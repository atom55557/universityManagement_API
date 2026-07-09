package com.example.umsa.mapper;

import com.example.umsa.dto.CourseShortResponse;
import com.example.umsa.entity.Course;

public class CourseMapper {

    public static CourseShortResponse courseToShortResponse(Course course){
        CourseShortResponse response = new CourseShortResponse();
        response.setCourseCode(course.getCourseCode());
        response.setCourseName(course.getCourseName());
        return response;
    }
}
