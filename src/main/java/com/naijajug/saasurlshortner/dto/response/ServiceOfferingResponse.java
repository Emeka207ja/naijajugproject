package com.naijajug.saasurlshortner.dto.response;

import com.naijajug.saasurlshortner.enums.ServiceOffering;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class ServiceOfferingResponse {
    private ServiceOffering service;
    private String description;
    private UUID serviceId;
}
