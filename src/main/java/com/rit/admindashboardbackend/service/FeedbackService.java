package com.rit.admindashboardbackend.service;

import com.rit.admindashboardbackend.model.Feedback;
import com.rit.admindashboardbackend.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository repo;

    public List<Feedback> getAll() {
        return repo.findAll();
    }

    public Feedback add(Feedback f) {
        return repo.save(f);
    }
}