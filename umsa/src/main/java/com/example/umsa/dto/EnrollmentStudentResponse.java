package com.example.umsa.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentStudentResponse {
    private String courseName;
    private LocalDate registerDate;
}
