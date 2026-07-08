package com.example.umsa.repository;

import com.example.umsa.entity.Student;
import org.apache.catalina.LifecycleState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    ;

    Optional<Student> findByUserEmail(String studentEmail);

    @Query(""" 
            SELECT s FROM Student s
            JOIN FETCH s.user
            WHERE s.department.departmentName = :departmentName
            """)
    List<Student> findAllByDepartmentNameWithUser(@Param("departmentName") String departmentName);

    @Query("""
            SELECT DISTINCT s FROM Student s
            JOIN FETCH s.user
            JOIN FETCH s.department
            LEFT JOIN FETCH s.enrollments
            """)
    List<Student> findAllWithDetails();


    @Query("""
            SELECT s FROM Student s
            JOIN FETCH s.user
            JOIN FETCH s.department
            LEFT JOIN FETCH s.enrollments
            WHERE s.user.email = :email
            """)
    Optional<Student> findByUserEmailWithDetails(@Param("email") String email);
}
