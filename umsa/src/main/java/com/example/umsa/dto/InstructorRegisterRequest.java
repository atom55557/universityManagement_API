package com.example.umsa.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InstructorRegisterRequest {

    private String firstName;
    private String LastName;
    private String email;
    private String password;
    private String academicTitle;

    private Long department_id;
}
