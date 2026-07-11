package com.example.umsa.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.aspectj.bridge.IMessage;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthRequest {
    @NotBlank(message = "Email boş olamaz.")
    private String email;
    @NotBlank(message = "Şifre boş olamaz")
    private String password;
}
