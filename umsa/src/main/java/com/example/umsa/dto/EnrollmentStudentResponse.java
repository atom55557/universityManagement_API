package com.example.umsa.dto;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentStudentResponse {
    private String courseCode;
    private String courseName;
    private LocalDateTime registerDate;
}
