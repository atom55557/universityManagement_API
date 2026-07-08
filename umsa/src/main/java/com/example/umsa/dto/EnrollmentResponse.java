package com.example.umsa.dto;

import com.example.umsa.enums.Semester;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentResponse {
    private String email;
    private String courseName;
    private LocalDateTime registerDate;
    private Semester semester;
}
