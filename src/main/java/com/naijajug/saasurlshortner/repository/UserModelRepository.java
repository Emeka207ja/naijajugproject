package com.naijajug.saasurlshortner.repository;

import com.naijajug.saasurlshortner.dto.proxy.UserProxy;
import com.naijajug.saasurlshortner.enums.Roles;
import com.naijajug.saasurlshortner.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
@Repository
public interface UserModelRepository extends JpaRepository<UserModel, UUID> {
    Optional<UserModel>findByEmail(String email);
    Optional<UserModel> findById(UUID id);


    @Query("SELECT new com.naijajug.saasurlshortner.dto.proxy.UserProxy(u.id,u.name," +
            "u.password," +
            "u.email," +
            "u.createdDate," +
            "u.updatedDate," +
            "u.userType) FROM UserModel u WHERE u.email = :email")
    Optional<UserProxy>findUserByEmail(@Param("email") String email);

    @Query("SELECT new com.naijajug.saasurlshortner.dto.proxy.UserProxy(u.id,u.name," +
            "u.password," +
            "u.email," +
            "u.createdDate," +
            "u.updatedDate," +
            "u.userType) FROM UserModel u WHERE u.id = :id")
    Optional<UserProxy>findUserById(@Param("id") UUID id);

    @Query("SELECT u.roles FROM UserModel u WHERE u.id = :id")
    Set<Roles> getUserRoles(@Param("id") UUID id);

}
