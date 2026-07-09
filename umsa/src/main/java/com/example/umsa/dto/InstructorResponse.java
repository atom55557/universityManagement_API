package com.example.umsa.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InstructorResponse {

    private String email;
    private String academicTitle;
    private List<CourseShortResponse> courses;
    private String departmentName;
}
