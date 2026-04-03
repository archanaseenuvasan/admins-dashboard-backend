package com.rit.admindashboardbackend.repository;
import com.rit.admindashboardbackend.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
public interface NotificationRepository extends JpaRepository<Notification, Long> {
}