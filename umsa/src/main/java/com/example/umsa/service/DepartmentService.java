package com.example.umsa.service;

import com.example.umsa.dto.DepartmentCreateRequest;
import com.example.umsa.dto.DepartmentResponse;
import com.example.umsa.dto.StudentShortResponse;
import com.example.umsa.entity.Department;
import com.example.umsa.entity.Faculty;
import com.example.umsa.mapper.DepartmentMapper;
import com.example.umsa.repository.DepartmentRepository;
import com.example.umsa.repository.FacultyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final FacultyRepository facultyRepository;

    public List<DepartmentResponse> getAllDepartments(){
        return departmentRepository.findAll().stream().map(DepartmentMapper::departmentToResponse).toList();
    }

    public Department createDepartment(DepartmentCreateRequest request){
        Faculty faculty = facultyRepository.findByFacultyName(request.getFacultyName())
                .orElseThrow(() -> new RuntimeException("Bölüm veritabanında bulunamadı."));

        Department department = new Department();
        department.setDepartmentCode(request.getDepartmentCode());
        department.setDepartmentName(request.getDepartmentName());
        department.setFaculty(faculty);

        return departmentRepository.save(department);
    }



}
