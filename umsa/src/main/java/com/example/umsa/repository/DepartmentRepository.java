package com.example.umsa.repository;

import com.example.umsa.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department,Long> {

    Optional<Department> findByDepartmentName(String departmentName);

    boolean existsByDepartmentName(String departmentName);


    List<Department> findAllByFacultyFacultyName(String facultyName);


    @Query("""
            SELECT d FROM Department d
            JOIN FETCH d.faculty
            """)
    List<Department> findAllWithDetails();
}
