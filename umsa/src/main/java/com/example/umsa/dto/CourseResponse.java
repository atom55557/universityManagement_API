package com.example.umsa.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class CourseResponse {
    private String courseCode;
    private String courseName;
}
