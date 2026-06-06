package com.naijajug.saasurlshortner.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequest {
    @Email(message = "please provide a valid email")
    private String email;
    @NotNull(message = "please provide password")
    @NotEmpty(message = "please provide password")
    private String password;
}
