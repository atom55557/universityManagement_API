package com.example.umsa.dto;

import com.example.umsa.enums.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {
    private String firstName;
    private String LastName;

    private String email;

    private String password;
}
