package com.example.umsa.dto;

import com.example.umsa.enums.Role;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
@Builder
public class RegisterRequest {
    private String firstName;
    private String LastName;

    private String email;

    private String password;
}
