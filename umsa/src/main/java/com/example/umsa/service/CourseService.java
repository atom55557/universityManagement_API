package com.example.umsa.service;

import com.example.umsa.dto.CourseCreateRequest;
import com.example.umsa.dto.CourseShortResponse;
import com.example.umsa.entity.*;
import com.example.umsa.mapper.CourseMapper;
import com.example.umsa.repository.CourseRepository;
import com.example.umsa.repository.DepartmentRepository;
import com.example.umsa.repository.InstructorRepository;
import com.example.umsa.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.List;

import static com.example.umsa.mapper.CourseMapper.courseToShortResponse;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;
    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Aktif kullanıcı veritabanında bulunamadı."));
    }

    private boolean isAdmin(){
        return SecurityContextHolder.getContext().getAuthentication().getAuthorities()
                .stream().anyMatch(a-> a.getAuthority().equals("ROLE_ADMIN"));
    }

    @Transactional
    public List<CourseShortResponse> getAllCourses(){
        return courseRepository.findAll().stream().map(CourseMapper::courseToShortResponse).toList();
    }

    @Transactional
    public CourseShortResponse createCourse(CourseCreateRequest request) throws  AccessDeniedException{

        if (!isAdmin()){
            throw new AccessDeniedException("Bu işlem için yetkiniz yok.");
        }

        if (courseRepository.findByCourseCode(request.getCourseCode()).isPresent()){
            throw new RuntimeException("Bu ders zaten kayıtlı.");
        }

        Department department = departmentRepository.findByDepartmentName(request.getDepartmentName())
                .orElseThrow(()-> new RuntimeException("Bölüm bulunamadı."));

        Instructor instructor = instructorRepository.findByUserEmail(request.getInstructorEmail())
                .orElseThrow(()-> new RuntimeException("Öğretim üyesi bulunamadı."));


        Course course = new Course();
        course.setCourseCode(request.getCourseCode());
        course.setCourseName(request.getCourseName());
        course.setCourseCredit(request.getCourseCredit());
        course.setQuota(request.getQuota());
        course.setInstructor(instructor);
        course.setDepartment(department);

        courseRepository.save(course);
        return  courseToShortResponse(course);
    }

    @Transactional
    public void deleteCourse(String courseCode) throws AccessDeniedException{
        if (!isAdmin()){
            throw new AccessDeniedException("Bu işlem için yetkiniz yok.");
        }
        Course course = courseRepository.findByCourseCode(courseCode)
                .orElseThrow(()->new IllegalStateException("Bu ders bulunamadı."));

        courseRepository.delete(course);
    }

    @Transactional
    public List<CourseShortResponse> instructorMyCourses(){
        User currentUser = getCurrentUser();
        Instructor instructor = currentUser.getInstructor();
        if (instructor == null){
            throw new RuntimeException("Bu işlem için akademisyen hesabı gereklidir.");
        }

        return courseRepository.findByInstructor(instructor).stream()
                .map(CourseMapper::courseToShortResponse).toList();

    }

    @Transactional
    public List<CourseShortResponse> getDepartmentCourses(String departmentName){
        Department department = departmentRepository.findByDepartmentName(departmentName)
                .orElseThrow(()-> new RuntimeException("Bölüm bulunamadı."));

        return courseRepository.findByDepartment(department).stream().map(CourseMapper::courseToShortResponse).toList();
    }
}
