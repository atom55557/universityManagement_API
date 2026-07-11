package com.example.umsa.mapper;

import com.example.umsa.dto.DepartmentFacultyResponse;
import com.example.umsa.dto.FacultyResponse;
import com.example.umsa.entity.Faculty;

import java.util.List;
import java.util.stream.Collectors;

public class FacultyMapper {
    public static FacultyResponse facultyToResponse(Faculty faculty){
        FacultyResponse response = new FacultyResponse();
        response.setFacultyName(faculty.getFacultyName());
        List<DepartmentFacultyResponse> departments = faculty.getDepartments()
                .stream().map(department -> new
                        DepartmentFacultyResponse(department.getDepartmentCode(),department.getDepartmentName()))
                .collect(Collectors.toList());
        response.setDepartments(departments);
        return  response;
    }
}
