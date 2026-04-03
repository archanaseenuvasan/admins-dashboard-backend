package com.rit.admindashboardbackend.repository;
import com.rit.admindashboardbackend.model.ClassroomSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassroomScheduleRepository extends JpaRepository<ClassroomSchedule, Long> {
}