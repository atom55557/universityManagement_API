package com.example.umsa.mapper;

import com.example.umsa.dto.EnrollmentStudentResponse;
import com.example.umsa.dto.StudentResponse;
import com.example.umsa.entity.Student;

import java.util.List;
import java.util.stream.Collectors;

public class StudentMapper {

    public static StudentResponse studentToResponse(Student student){
        StudentResponse response = new StudentResponse();
        response.setStudentNo(student.getStudentNo());
        response.setEmail(student.getUser().getEmail());
        response.setDepartmentName(student.getDepartment().getDepartmentName());
        response.setGpa(student.getGpa());
        List<EnrollmentStudentResponse> enrollments= student.getEnrollments().stream()
                .map(enrollment -> new EnrollmentStudentResponse(enrollment.getCourse().getCourseCode(),enrollment.getCourse().getCourseName(),enrollment.getRegisterDate()))
                .collect(Collectors.toList());
        response.setEnrollments(enrollments);

        return response;
    }
}
