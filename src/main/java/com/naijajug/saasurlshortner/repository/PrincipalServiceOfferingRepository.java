package com.naijajug.saasurlshortner.repository;

import com.naijajug.saasurlshortner.dto.proxy.PrincipalServiceProxy;

import com.naijajug.saasurlshortner.model.PrincipalServiceOffering;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Repository
public interface PrincipalServiceOfferingRepository extends JpaRepository<PrincipalServiceOffering, UUID> {
    @Query("SELECT new com.naijajug.saasurlshortner.dto.proxy.PrincipalServiceProxy(p.id,p.service,p.active,p.createdDate,p.updatedDate) FROM PrincipalServiceOffering p WHERE p.active = true")
    public List<PrincipalServiceProxy> fetchImplementedProducts();

    Optional<PrincipalServiceOffering> findById(UUID id);
}


