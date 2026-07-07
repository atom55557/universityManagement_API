package com.example.umsa.repository;

import com.example.umsa.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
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
}
