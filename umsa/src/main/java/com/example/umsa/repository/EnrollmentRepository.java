package com.example.umsa.repository;

import com.example.umsa.entity.Course;
import com.example.umsa.entity.Enrollment;
import com.example.umsa.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    boolean existsByStudentAndCourse(Student student, Course course);

    long countByCourse(Course course);

    Enrollment findByStudentAndCourse(Student student, Course course);

    @Query("""
            SELECT e FROM Enrollment e
            JOIN FETCH e.course
            WHERE e.student = :student
            """)
    List<Enrollment> findByStudentWithCourse(@Param("student") Student student);


    @Query("""
            SELECT e FROM Enrollment e
            JOIN FETCH e.student
            JOIN FETCH e.student.user
            JOIN FETCH e.course
            """)
    List<Enrollment> findAllWithDetails();
}
