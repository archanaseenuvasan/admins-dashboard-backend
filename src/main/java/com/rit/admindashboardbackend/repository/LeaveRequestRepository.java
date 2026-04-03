package com.rit.admindashboardbackend.repository;

import com.rit.admindashboardbackend.model.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
}