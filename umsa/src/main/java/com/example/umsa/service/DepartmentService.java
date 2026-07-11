package com.example.umsa.service;

import com.example.umsa.dto.DepartmentCreateRequest;
import com.example.umsa.dto.DepartmentFacultyResponse;
import com.example.umsa.dto.DepartmentResponse;
import com.example.umsa.entity.Department;
import com.example.umsa.entity.Faculty;
import com.example.umsa.exception.DuplicateRequestException;
import com.example.umsa.exception.ResourceNotFoundException;
import com.example.umsa.mapper.DepartmentMapper;
import com.example.umsa.repository.DepartmentRepository;
import com.example.umsa.repository.FacultyRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.umsa.mapper.DepartmentMapper.departmentToResponse;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final FacultyRepository facultyRepository;

    @Transactional
    public List<DepartmentResponse> getAllDepartments(){
        return departmentRepository.findAllWithDetails().stream().map(DepartmentMapper::departmentToResponse).toList();
    }

    @Transactional
    public DepartmentResponse createDepartment(DepartmentCreateRequest request){
        if(departmentRepository.existsByDepartmentName(request.getDepartmentName())){
            throw new DuplicateRequestException("Bu bölüm zaten kayıtlı.");
        }

        Faculty faculty = facultyRepository.findByFacultyName(request.getFacultyName())
                .orElseThrow(() -> new ResourceNotFoundException("Bölüm veritabanında bulunamadı."));

        Department department = new Department();
        department.setDepartmentCode(request.getDepartmentCode());
        department.setDepartmentName(request.getDepartmentName());
        department.setFaculty(faculty);

        departmentRepository.save(department);
        return departmentToResponse(department);
    }

    @Transactional
    public List<DepartmentFacultyResponse> getDepartmentsByFaculty(String facultyName){
        if(!facultyRepository.existsByFacultyName(facultyName)){
            throw new ResourceNotFoundException("Fakülte bulunamadı.");
        }

        return departmentRepository.findAllByFacultyFacultyName(facultyName).stream()
                .map(department -> new DepartmentFacultyResponse
                        (department.getDepartmentCode(), department.getDepartmentName())).toList();
    }


}
