package com.example.umsa.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseCreateRequest {

    @NotBlank(message = "Ders kodu boş olamaz.")
    private String courseCode;

    @NotBlank(message = "Ders adı boş olamaz.")
    private String courseName;

    @NotBlank(message = "Ders kredisi boş olamaz.")
    private Integer courseCredit;

    @NotBlank(message = "Öğretim üyesi seçiniz.")
    private String instructorEmail;

    @NotBlank(message = "Bölüm seçiniz")
    private String departmentName;

    @NotBlank(message = "Ders kotası boş olamaz.")
    private Long quota;
}
