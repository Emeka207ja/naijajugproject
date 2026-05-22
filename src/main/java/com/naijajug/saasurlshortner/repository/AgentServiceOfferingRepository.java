package com.naijajug.saasurlshortner.repository;

import com.naijajug.saasurlshortner.model.AgentServiceOffering;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public interface AgentServiceOfferingRepository extends JpaRepository<AgentServiceOffering, UUID> {
}
