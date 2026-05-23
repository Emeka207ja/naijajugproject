package com.naijajug.saasurlshortner.dto.request;

import com.naijajug.saasurlshortner.enums.Roles;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Set;
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserRequest {
    @NotNull
    @NotEmpty(message = "provide a name")
    private String name;
    @Email(message = "provide a valid email")
    private String email;
    private String password;
    @Deprecated
    private Set<Roles> roles;
}
