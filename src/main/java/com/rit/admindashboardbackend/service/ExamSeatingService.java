package com.rit.admindashboardbackend.service;

import com.rit.admindashboardbackend.model.ExamSeating;
import com.rit.admindashboardbackend.repository.ExamSeatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamSeatingService {

    @Autowired
    private ExamSeatingRepository repo;

    public List<ExamSeating> getAll() {
        return repo.findAll();
    }

    public ExamSeating add(ExamSeating e) {
        return repo.save(e);
    }
}