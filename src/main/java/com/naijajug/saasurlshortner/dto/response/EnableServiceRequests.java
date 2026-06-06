package com.naijajug.saasurlshortner.dto.response;

import com.naijajug.saasurlshortner.enums.ServiceOffering;
import com.naijajug.saasurlshortner.enums.ServiceRequestStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;
@Data
@AllArgsConstructor
public class EnableServiceRequests {
    private UUID serviceId;
    private String serviceName;
    private String companyName;
    private ServiceRequestStatus status;
    LocalDateTime createdDate;
}
