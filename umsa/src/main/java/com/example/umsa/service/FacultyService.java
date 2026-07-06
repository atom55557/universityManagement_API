package com.example.umsa.service;

import com.example.umsa.dto.FacultyCreateRequest;
import com.example.umsa.entity.Faculty;
import com.example.umsa.repository.FacultyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FacultyService {

    private final FacultyRepository facultyRepository;

    public Faculty createFaculty(FacultyCreateRequest request){
        if(facultyRepository.findByFacultyName(request.getFacultyName()).isPresent()){
            throw new RuntimeException("Bu fakülte zaten kayıtlı.");
        }

        Faculty faculty = new Faculty();
        faculty.setFacultyName(request.getFacultyName());
        return facultyRepository.save(faculty);
    }
}
