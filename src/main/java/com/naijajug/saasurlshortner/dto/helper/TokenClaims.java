package com.naijajug.saasurlshortner.dto.helper;

import com.naijajug.saasurlshortner.enums.Roles;
import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class TokenClaims {
    private String username;
    private String userSessionId;
    private String tenancyId;
    private Set<Roles> roles;
}
