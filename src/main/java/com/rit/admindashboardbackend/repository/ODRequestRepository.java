package com.rit.admindashboardbackend.repository;

import com.rit.admindashboardbackend.model.ODRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ODRequestRepository extends JpaRepository<ODRequest, Long> {
}