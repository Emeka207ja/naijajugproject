package com.naijajug.saasurlshortner.repository;

import com.naijajug.saasurlshortner.dto.proxy.EnableServiceRequestProxy;
import com.naijajug.saasurlshortner.enums.ServiceRequestStatus;
import com.naijajug.saasurlshortner.model.EnableServiceRequestModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;
@Repository
public interface EnableServiceRequestRepository extends JpaRepository<EnableServiceRequestModel, UUID> {

    @Query("SELECT new com.naijajug.saasurlshortner.dto.proxy.EnableServiceRequestProxy(e.id," +
            "e.serviceId," +
            "p.service," +
            "a.adminId," +
            "c.name," +
            "e.status," +
            "e.createdDate," +
            "e.updatedDate) " +
            "FROM EnableServiceRequestModel e " +
            "JOIN AgentServiceOffering a ON a.id = e.serviceId " +
            "JOIN PrincipalServiceOffering p ON p.id = a.principalServiceId " +
            "JOIN Company c ON c.id = a.companyId " +
            "WHERE e.status = :status")
    List<EnableServiceRequestProxy> fetchPendingServiceRequest(@Param("status")ServiceRequestStatus status);
}



//public EnableServiceRequestProxy(UUID id, UUID serviceId, ServiceOffering serviceName,
//                                 UUID adminId, String companyName, ServiceRequestStatus status,
//                                 LocalDateTime createdDate, LocalDateTime updatedDate) {

//public class EnableServiceRequestModel {
//    @Id
//    @GeneratedValue(strategy = GenerationType.UUID)
//    private UUID id;
//    @Column(name = "service_id")
//    private UUID serviceId;
//    @Column(name = "admin_id")
//    private UUID adminId;
//    @Column(name = "service_request_status")
//    @Enumerated(EnumType.STRING)
//    private ServiceRequestStatus status;
//    @CreationTimestamp
//    @Column(name = "created_date")
//    LocalDateTime createdDate;
//    @UpdateTimestamp
//    @Column(name = "updated_date")
//    LocalDateTime updatedDate;
//}
