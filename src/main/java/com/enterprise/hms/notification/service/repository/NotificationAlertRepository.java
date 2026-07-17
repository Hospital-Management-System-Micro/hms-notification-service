package com.enterprise.hms.notification.service.repository;

import com.enterprise.hms.notification.service.domain.entity.NotificationAlert;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface NotificationAlertRepository extends JpaRepository<NotificationAlert, UUID> {
    
    // Performance optimized custom query example
    @Query("SELECT e FROM NotificationAlert e WHERE e.status = :status")
    List<NotificationAlert> findByStatus(@Param("status") String status);
}
