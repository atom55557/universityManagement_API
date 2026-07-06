package com.example.umsa.service;

import com.example.umsa.dto.CourseCreateRequest;
import com.example.umsa.entity.Course;
import com.example.umsa.entity.Department;
import com.example.umsa.entity.Instructor;
import com.example.umsa.entity.User;
import com.example.umsa.repository.CourseRepository;
import com.example.umsa.repository.DepartmentRepository;
import com.example.umsa.repository.InstructorRepository;
import com.example.umsa.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;
    private final DepartmentRepository departmentRepository;

    @Transactional
    public Course createCourse(CourseCreateRequest request){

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

        return courseRepository.save(course);
    }

}
