package com.example.umsa.dto;

import com.example.umsa.entity.Department;
import com.example.umsa.entity.Instructor;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class CourseCreateRequest {

    private String courseCode;
    private String courseName;
    private Integer courseCredit;

    private String instructorEmail;
    private String departmentName;

    private Long quota;
}
