package com.rit.admindashboardbackend.repository;

import com.rit.admindashboardbackend.model.ExamSeating;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamSeatingRepository extends JpaRepository<ExamSeating, Long> {
}