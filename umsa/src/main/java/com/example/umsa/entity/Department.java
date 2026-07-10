package com.example.umsa.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.sql.results.graph.Fetch;

import java.util.List;

@Entity
@Getter
@Setter
@RequiredArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String departmentCode;

    @Column(unique = true, nullable = false)
    private String departmentName;

    //başkan ?
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "faculty_id", nullable = false)
    private Faculty faculty;

    @OneToMany(mappedBy = "department")
    private List<Student> students;

    @OneToMany(mappedBy = "department")
    private List<Instructor> instructors;

    @OneToMany(mappedBy = "department")
    private List<Course> courses;
}
