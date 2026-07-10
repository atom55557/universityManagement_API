package com.example.umsa.repository;

import com.example.umsa.entity.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Repository
public interface FacultyRepository extends JpaRepository<Faculty, Long> {
    Optional<Faculty> findByFacultyName(String facultyName);


    boolean existsByFacultyName(String facultyName);

    @Query("""
            SELECT f FROM Faculty f
            JOIN FETCH f.departments
            """)
    List<Faculty> findAllWithDetails();
}
