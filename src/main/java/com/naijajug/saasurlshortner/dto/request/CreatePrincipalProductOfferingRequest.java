package com.naijajug.saasurlshortner.dto.request;

import com.naijajug.saasurlshortner.enums.ServiceOffering;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreatePrincipalProductOfferingRequest {
    @NotNull
    private ServiceOffering serviceOffering;
}
