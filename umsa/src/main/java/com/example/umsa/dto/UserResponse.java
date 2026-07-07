package com.example.umsa.dto;


import com.example.umsa.enums.Role;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class UserResponse {

    private String firstName;
    private String LastName;

    private String email;

    private Role role;
}
