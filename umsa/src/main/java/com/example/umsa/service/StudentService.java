package com.example.umsa.service;

import com.example.umsa.dto.StudentRegisterRequest;
import com.example.umsa.dto.StudentResponse;
import com.example.umsa.dto.StudentShortResponse;
import com.example.umsa.entity.Department;
import com.example.umsa.entity.Student;
import com.example.umsa.entity.User;
import com.example.umsa.enums.Role;
import com.example.umsa.exception.DuplicateRequestException;
import com.example.umsa.exception.ForbiddenOperationException;
import com.example.umsa.exception.ResourceNotFoundException;
import com.example.umsa.mapper.StudentMapper;
import com.example.umsa.repository.DepartmentRepository;
import com.example.umsa.repository.StudentRepository;
import com.example.umsa.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.List;

import static com.example.umsa.mapper.StudentMapper.studentToResponse;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final PasswordEncoder passwordEncoder;


    private Boolean isAdmin(){
        return SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }


    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Aktif kullanıcı veritabanında bulunamadı."));
    }

    @Transactional
    public List<StudentResponse> getAllStudents() {
        if (!isAdmin()){
            throw new ForbiddenOperationException("Bu işlem için yetkiniz yok.");
        }
        return studentRepository.findAllWithDetails().stream().map(StudentMapper::studentToResponse).toList();
    }

    @Transactional
    public StudentResponse createStudent(StudentRegisterRequest request)  {
        if (!isAdmin()){
            throw new ForbiddenOperationException("Bu işlem için yetkiniz yok.");
        }

        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new DuplicateRequestException("Bu kullanıcı zaten kayıtlı.");
        }

        Department department = departmentRepository.findById(request.getDepartment_id()).orElseThrow();
        User user = new User();
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.STUDENT);
        userRepository.save(user);

        Student student = new Student();
        student.setStudentNo(request.getStudentNo());
        student.setDepartment(department);
        student.setUser(user);
        studentRepository.save(student);
        return studentToResponse(student);
    }

    @Transactional
    public StudentResponse getMyDetails(){
        User currentUser = getCurrentUser();
        Student student= studentRepository.findByUserEmailWithDetails(currentUser.getEmail())
                .orElseThrow(()-> new ResourceNotFoundException("Kullanıcı bulunamadı."));

        return studentToResponse(student);
    }

    @Transactional
    public List<StudentShortResponse> getDepartmentStudents(String departmentName) {
        if (!isAdmin()){
            throw new ForbiddenOperationException("Bu işlem için yetkiniz yok.");
        }
        if(!departmentRepository.existsByDepartmentName(departmentName)){
            throw new ResourceNotFoundException("Bölüm bulunamadı.");
        }
        return studentRepository.findAllByDepartmentNameWithUser(departmentName).stream()
                .map(student -> new StudentShortResponse(student.getUser().getEmail(), student.getStudentNo()))
                .toList();
    }


}
