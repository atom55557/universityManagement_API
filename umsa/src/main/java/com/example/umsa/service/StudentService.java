package com.example.umsa.service;

import com.example.umsa.dto.StudentRegisterRequest;
import com.example.umsa.entity.Department;
import com.example.umsa.entity.Student;
import com.example.umsa.entity.User;
import com.example.umsa.repository.DepartmentRepository;
import com.example.umsa.repository.StudentRepository;
import com.example.umsa.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final PasswordEncoder passwordEncoder;

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Aktif kullanıcı veritabanında bulunamadı."));
    }


    @Transactional
    public Student createStudent(StudentRegisterRequest request){
        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Bu kullanıcı zaten kayıtlı.");
        }

        Department department = departmentRepository.findById(request.getDepartment_id()).orElseThrow();
        User user = new User();
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setPassword(request.getPassword());
        user.setLastName(passwordEncoder.encode(request.getLastName()));
        userRepository.save(user);

        Student student = new Student();
        student.setStudentNo(request.getStudentNo());
        student.setDepartment(department);
        student.setUser(user);
        return studentRepository.save(student);

    }


    public Student addCourseToStudent(String courseCode){

    }

}
