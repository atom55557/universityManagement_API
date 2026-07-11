package com.example.umsa.service;

import com.example.umsa.dto.EnrollmentCreateRequest;
import com.example.umsa.dto.EnrollmentResponse;
import com.example.umsa.dto.EnrollmentStudentResponse;
import com.example.umsa.entity.Course;
import com.example.umsa.entity.Enrollment;
import com.example.umsa.entity.Student;
import com.example.umsa.entity.User;
import com.example.umsa.enums.Semester;
import com.example.umsa.exception.DuplicateRequestException;
import com.example.umsa.exception.ForbiddenOperationException;
import com.example.umsa.exception.InvalidOperationException;
import com.example.umsa.exception.ResourceNotFoundException;
import com.example.umsa.mapper.EnrollmentMapper;
import com.example.umsa.repository.CourseRepository;
import com.example.umsa.repository.EnrollmentRepository;
import com.example.umsa.repository.StudentRepository;
import com.example.umsa.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.List;

import static com.example.umsa.mapper.EnrollmentMapper.enrollmentToResponse;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    private boolean isAdmin(){
        return SecurityContextHolder.getContext().getAuthentication().getAuthorities()
                .stream().anyMatch(a-> a.getAuthority().equals("ROLE_ADMIN"));
    }


    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Aktif kullanıcı veritabanında bulunamadı."));
    }

    @Transactional
    public List<EnrollmentResponse> getAllEnrollments() {
        if (!isAdmin()){
            throw new ForbiddenOperationException("Bu işlem için yetkiniz yok.");
        }
        return enrollmentRepository.findAllWithDetails().stream().map(EnrollmentMapper::enrollmentToResponse).toList();
    }



    @Transactional
    public EnrollmentResponse createEnrollment(EnrollmentCreateRequest request) {
        if (!isAdmin()){
            throw  new ForbiddenOperationException("Bu işlem için yetkiniz yok.");
        }

        Student student = studentRepository.findByUserEmail(request.getStudentEmail())
                .orElseThrow(()-> new ResourceNotFoundException("Öğrenci bulunamadı."));

        Course course = courseRepository.findByCourseCode(request.getCourseCode())
                .orElseThrow(()-> new ResourceNotFoundException("Ders bulunamadı."));

        if(enrollmentRepository.existsByStudentAndCourse(student,course)){
            throw new DuplicateRequestException("Ders kaydı bulunmakta.");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setSemester(Semester.FALL);

        enrollmentRepository.save(enrollment);
        return enrollmentToResponse(enrollment);
    }

    @Transactional
    public EnrollmentResponse studentCreateEnrollment(String courseCode){
        User currentUser = getCurrentUser();
        Student student = currentUser.getStudent();
        if(student == null){
            throw new ForbiddenOperationException("Bu işlem için öğrenci hesabı gereklidir.");
        }

        Course course = courseRepository.findByCourseCode(courseCode)
                .orElseThrow(()-> new ResourceNotFoundException("Ders bulunamadı."));

        if(enrollmentRepository.existsByStudentAndCourse(student,course )){
            throw new DuplicateRequestException("Bu derse zaten kayıtlısınız");
        }

        long currentEnrollmentCount = enrollmentRepository.countByCourse(course);
        if (currentEnrollmentCount >= course.getQuota()){
            throw new InvalidOperationException("Bu dersin kotası dolu.");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setSemester(Semester.FALL);
        enrollmentRepository.save(enrollment);
        return enrollmentToResponse(enrollment);
    }

    @Transactional
    public void studentDeleteEnrollment(String courseCode){
        User currentUser = getCurrentUser();
        Student student = currentUser.getStudent();
        if(student == null){
            throw new ForbiddenOperationException("Bu işlem için öğrenci hesabı gereklidir.");
        }
        Course course = courseRepository.findByCourseCode(courseCode)
                .orElseThrow(()-> new ResourceNotFoundException("Ders bulunamadı."));

        if (!enrollmentRepository.existsByStudentAndCourse(student, course)){
            throw new ResourceNotFoundException("Bu ders kaydı yoktur.");
        }

        Enrollment enrollment = enrollmentRepository.findByStudentAndCourse(student, course);

        enrollmentRepository.delete(enrollment);

    }

    @Transactional
    public List<EnrollmentStudentResponse> studentGetMyEnrollments(){
        User currentUser = getCurrentUser();
        Student student = currentUser.getStudent();
        if(student == null){
            throw new ForbiddenOperationException("Bu işlem için öğrenci hesabı gereklidir");
        }
        return enrollmentRepository.findByStudentWithCourse(student).stream()
                .map(enrollment -> new EnrollmentStudentResponse(enrollment.getCourse().getCourseCode(), enrollment.getCourse().getCourseName()
                        ,enrollment.getRegisterDate())).toList();
    }
}
