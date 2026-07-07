package com.example.umsa.mapper;

import com.example.umsa.dto.DepartmentResponse;
import com.example.umsa.entity.Department;

public class DepartmentMapper {
    public static DepartmentResponse departmentToResponse(Department department){
        DepartmentResponse response = new DepartmentResponse();
        response.setDepartmentName(department.getDepartmentName());
        response.setFacultyName(department.getFaculty().getFacultyName());
        response.setDepartmentCode(department.getDepartmentCode());
        return response;
    }
}
