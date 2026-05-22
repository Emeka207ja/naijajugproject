package com.naijajug.saasurlshortner.repository;

import com.naijajug.saasurlshortner.dto.proxy.PrincipalServiceProxy;
import com.naijajug.saasurlshortner.dto.response.ServiceOfferingResponse;
import com.naijajug.saasurlshortner.enums.ServiceOffering;
import com.naijajug.saasurlshortner.model.PrincipalServiceOffering;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Repository
public interface PrincipalServiceOfferingRepository extends JpaRepository<PrincipalServiceOffering, UUID> {
    @Query("SELECT new com.naijajug.saasurlshortner.dto.proxy.PrincipalServiceProxy() FROM PrincipalServiceOffering p WHERE p.status = true")
    public List<PrincipalServiceProxy> fetchImplementedProducts();
}

