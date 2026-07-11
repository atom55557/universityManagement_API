package com.example.umsa.service;

import com.example.umsa.dto.FacultyCreateRequest;
import com.example.umsa.dto.FacultyResponse;
import com.example.umsa.entity.Faculty;
import com.example.umsa.exception.DuplicateRequestException;
import com.example.umsa.mapper.FacultyMapper;
import com.example.umsa.repository.FacultyRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.umsa.mapper.FacultyMapper.facultyToResponse;

@Service
@RequiredArgsConstructor
public class FacultyService {

    private final FacultyRepository facultyRepository;

    @Transactional
    public List<FacultyResponse> getAllFaculties(){
        return facultyRepository.findAllWithDetails().stream().map(FacultyMapper::facultyToResponse).toList();
    }


    @Transactional
    public FacultyResponse createFaculty(FacultyCreateRequest request){
        if(facultyRepository.findByFacultyName(request.getFacultyName()).isPresent()){
            throw new DuplicateRequestException("Bu fakülte zaten kayıtlı.");
        }

        Faculty faculty = new Faculty();
        faculty.setFacultyName(request.getFacultyName());
        facultyRepository.save(faculty);
        return facultyToResponse(faculty);
    }
}
