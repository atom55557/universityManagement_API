package com.example.umsa.mapper;

import com.example.umsa.dto.EnrollmentResponse;
import com.example.umsa.entity.Enrollment;

public class EnrollmentMapper {

    public static EnrollmentResponse enrollmentToResponse(Enrollment enrollment){
        EnrollmentResponse response= new EnrollmentResponse();
        response.setCourseName(enrollment.getCourse().getCourseName());
        response.setEmail(enrollment.getStudent().getUser().getEmail());
        response.setRegisterDate(enrollment.getRegisterDate());
        response.setSemester(enrollment.getSemester());

        return response;
    }
}
