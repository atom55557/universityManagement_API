package com.example.umsa.dto;


import com.example.umsa.enums.Semester;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@RequiredArgsConstructor
public class EnrollmentCreateRequest {

    private String studentEmail;


    private String courseCode;

    private LocalDate registerDate;


}
