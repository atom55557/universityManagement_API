package com.example.umsa.dto;

import com.example.umsa.enums.Semester;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentResponse {
    private String email;
    private String courseName;
    private LocalDate registerDate;
    private Semester semester;
}
