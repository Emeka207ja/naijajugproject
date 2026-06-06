package com.naijajug.saasurlshortner.repository;

import com.naijajug.saasurlshortner.dto.proxy.CustomerProxy;
import com.naijajug.saasurlshortner.dto.response.CustomerProfile;
import com.naijajug.saasurlshortner.model.CustomerModel;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;
@Repository
public interface CustomerRepository extends JpaRepository<CustomerModel, UUID> {

    @Query("SELECT new com.naijajug.saasurlshortner.dto.proxy.CustomerProxy(c.name," +
            "c.id," +
            "c.email," +
            "c.userId," +
            "c.companyId,c.createdDate," +
            "c.updatedDate," +
            "coy.name,coy.adminId) FROM CustomerModel c JOIN Company coy ON coy.id = c.companyId " +
            "WHERE c.id = :id")
    Optional<CustomerProxy> findCustomerById(@Param("id") UUID id);


    @Query("SELECT new com.naijajug.saasurlshortner.dto.proxy.CustomerProxy(c.name," +
            "c.id," +
            "c.email," +
            "c.userId," +
            "c.companyId,c.createdDate," +
            "c.updatedDate," +
            "coy.name,coy.adminId) FROM CustomerModel c JOIN Company coy ON coy.id = c.companyId " +
            "WHERE c.userId = :userId")
    Optional<CustomerProxy> findCustomerByUserId(@Param("userId") UUID userId);

    @Query("SELECT new com.naijajug.saasurlshortner.dto.proxy.CustomerProxy(c.name," +
            "c.id," +
            "c.email," +
            "c.userId," +
            "c.companyId,c.createdDate," +
            "c.updatedDate," +
            "coy.name,coy.adminId) FROM CustomerModel c JOIN Company coy ON coy.id = c.companyId " +
            "WHERE c.email = :email " +
            "AND c.companyId = :companyId")
    Optional<CustomerProxy> findCustomerByEmailAndCompanyId(@Param("email") String email,@Param("companyId") UUID companyId);

}
