package com.naijajug.saasurlshortner.dto.request;

import com.naijajug.saasurlshortner.enums.ServiceOffering;
import org.springframework.lang.Nullable;

import java.util.UUID;

public class CreateProductOffering {
    @Nullable
    private ServiceOffering serviceOffering;
    @Nullable
    private UUID companyId;
    @Nullable
    private UUID serviceId;
}
