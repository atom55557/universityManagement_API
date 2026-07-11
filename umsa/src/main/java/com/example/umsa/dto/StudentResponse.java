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
public class StudentResponse {



    private String email;

    private String studentNo;

    private String departmentName;

    private List<EnrollmentStudentResponse> enrollments;

    private Double gpa;
}
