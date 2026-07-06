package com.example.umsa.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class DepartmentCreateRequest {

    private String departmentCode;

    private String departmentName;

    private String facultyName;
}
