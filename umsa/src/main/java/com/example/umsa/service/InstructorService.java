package com.example.umsa.service;

import com.example.umsa.dto.InstructorRegisterRequest;
import com.example.umsa.dto.InstructorResponse;
import com.example.umsa.dto.InstructorShortResponse;
import com.example.umsa.entity.Department;
import com.example.umsa.entity.Instructor;
import com.example.umsa.entity.User;
import com.example.umsa.enums.Role;
import com.example.umsa.exception.DuplicateRequestException;
import com.example.umsa.exception.ForbiddenOperationException;
import com.example.umsa.exception.ResourceNotFoundException;
import com.example.umsa.mapper.InstructorMapper;
import com.example.umsa.repository.DepartmentRepository;
import com.example.umsa.repository.InstructorRepository;
import com.example.umsa.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.List;

import static com.example.umsa.mapper.InstructorMapper.instructorToResponse;

@Service
@RequiredArgsConstructor
public class InstructorService {

    private final InstructorRepository instructorRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final DepartmentRepository departmentRepository;

    private Boolean isAdmin(){
        return SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    @Transactional
    public List<InstructorResponse> getAllInstructors(){
        return instructorRepository.findAllWithDetails().stream().map(InstructorMapper::instructorToResponse).toList();
    }

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Aktif kullanıcı veritabanında bulunamadı."));
    }

    @Transactional
    public InstructorResponse createInstructor(InstructorRegisterRequest request) {
        if(!isAdmin()){
            throw new ForbiddenOperationException("Bu işlem için yetkiniz yok.");
        }

        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new DuplicateRequestException("Bu kullanıcı zaten kayıtlı.");
        }

        Department department = departmentRepository.findById(request.getDepartment_id())
                .orElseThrow(()-> new ResourceNotFoundException("Bölüm bulunamadı."));
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.INSTRUCTOR);
        userRepository.save(user);

        Instructor instructor = new Instructor();
        instructor.setUser(user);
        instructor.setAcademicTitle(request.getAcademicTitle());
        instructor.setDepartment(department);

        instructorRepository.save(instructor);

        return instructorToResponse(instructor);
    }

    @Transactional
    public InstructorResponse getMyDetails(){
        User currentUser = getCurrentUser();
        Instructor instructor = instructorRepository.findByUserEmailWithDetails(currentUser.getEmail())
                .orElseThrow(()-> new ResourceNotFoundException("Kullanıcı bulunamadı."));
        return instructorToResponse(instructor);
    }

    @Transactional
    public List<InstructorShortResponse> getDepartmentInstructors(String departmentName){
        Department department = departmentRepository.findByDepartmentName(departmentName)
                .orElseThrow(()-> new ResourceNotFoundException("Bölüm bulunamadı."));

        return instructorRepository.findByDepartmentWithUser(department).stream()
                .map(instructor ->
                        new InstructorShortResponse(instructor.getUser().getEmail(), instructor.getAcademicTitle()) ).toList();
    }
}
