package com.example.umsa.dto;


import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class StudentResponse {



    private String email;

    private String studentNo;

    private String departmentName;

    private List<EnrollmentStudentResponse> enrollments;

    private String gpa;
}
