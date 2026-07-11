package com.example.umsa.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentCreateRequest {
    @NotBlank(message = "Bölüm kodu boş olamaz")
    private String departmentCode;

    @NotBlank(message = "Bölüm adı boş olamaz.")
    private String departmentName;

    @NotBlank(message = "Fakülte seçilmelidir")
    private String facultyName;
}
