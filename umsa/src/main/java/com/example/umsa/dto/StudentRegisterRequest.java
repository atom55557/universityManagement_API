package com.example.umsa.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class StudentRegisterRequest {

    private String firstName;
    private String LastName;
    private String email;
    private String password;
    private String studentNo;
    private Long department_id;
}
