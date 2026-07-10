package com.example.umsa.repository;

import com.example.umsa.entity.Department;
import com.example.umsa.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Long> {
    Optional<Instructor> findByUserEmail(String email);


    @Query("""
            SELECT DISTINCT i FROM Instructor i
            JOIN FETCH i.user
            JOIN FETCH i.department
            LEFT JOIN FETCH i.courses
            """)
    List<Instructor> findAllWithDetails();


    @Query("""
            SELECT i FROM Instructor i
            JOİN FETCH i.user
            JOİN FETCH i.department
            LEFT JOİN FETCH i.courses
            WHERE i.user.email = :email 
            """)
    Optional<Instructor> findByUserEmailWithDetails(@Param("email") String email);

    @Query("""
            SELECT i FROM Instructor i
            JOIN FETCH i.user
            WHERE i.department = :department
            """)
    List<Instructor> findByDepartmentWithUser(@Param("department") Department department);
}
