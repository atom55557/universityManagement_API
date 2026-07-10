package com.example.umsa.dto;


import com.example.umsa.enums.Semester;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentCreateRequest {

    private String studentEmail;


    private String courseCode;



}
