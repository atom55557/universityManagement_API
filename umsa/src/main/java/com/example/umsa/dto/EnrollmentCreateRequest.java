package com.example.umsa.dto;


import com.example.umsa.enums.Semester;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentCreateRequest {

    @NotBlank(message = "Öğrenci seçilmelidir.")
    private String studentEmail;

    @NotBlank(message = "Ders seçilmelidir.")
    private String courseCode;



}
