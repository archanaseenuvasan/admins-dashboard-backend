package com.rit.admindashboardbackend.service;

import com.rit.admindashboardbackend.model.ClassroomSchedule;
import com.rit.admindashboardbackend.repository.ClassroomScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassroomScheduleService {

    @Autowired
    private ClassroomScheduleRepository repo;

    public List<ClassroomSchedule> getAll() {
        return repo.findAll();
    }

    public ClassroomSchedule add(ClassroomSchedule c) {
        return repo.save(c);
    }
}