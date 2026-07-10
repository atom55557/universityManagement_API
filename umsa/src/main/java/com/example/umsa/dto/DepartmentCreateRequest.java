package com.example.umsa.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentCreateRequest {

    private String departmentCode;

    private String departmentName;

    private String facultyName;
}
