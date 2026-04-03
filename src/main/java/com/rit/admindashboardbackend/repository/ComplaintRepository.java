package com.rit.admindashboardbackend.repository;

import com.rit.admindashboardbackend.model.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    long countByStatus(String status);
}