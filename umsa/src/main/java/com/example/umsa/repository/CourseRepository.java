package com.example.umsa.repository;

import com.example.umsa.dto.CourseShortResponse;
import com.example.umsa.entity.Course;
import com.example.umsa.entity.Department;
import com.example.umsa.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    Optional<Course> findByCourseCode(String courseCode);

    boolean existsByCourseCode(String courseCode);

    List<Course> findByInstructor(Instructor instructor);

    List<Course> findByDepartment(Department department);
}
