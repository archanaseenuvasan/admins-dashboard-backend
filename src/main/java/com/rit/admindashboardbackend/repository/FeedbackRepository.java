package com.rit.admindashboardbackend.repository;

import com.rit.admindashboardbackend.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
}
