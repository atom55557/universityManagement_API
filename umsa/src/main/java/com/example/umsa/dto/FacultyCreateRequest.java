package com.example.umsa.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FacultyCreateRequest {
    @NotBlank(message = "Fakülte adı boş olamaz.")
    private String facultyName;
}
