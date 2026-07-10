package com.example.umsa.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseCreateRequest {

    private String courseCode;
    private String courseName;
    private Integer courseCredit;

    private String instructorEmail;
    private String departmentName;

    private Long quota;
}
