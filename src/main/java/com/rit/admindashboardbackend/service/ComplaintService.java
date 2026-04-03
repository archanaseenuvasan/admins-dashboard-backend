package com.rit.admindashboardbackend.service;

import com.rit.admindashboardbackend.model.Complaint;
import com.rit.admindashboardbackend.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository repo;

    public List<Complaint> getAll() {
        return repo.findAll();
    }

    public Complaint add(Complaint c) {
        c.setStatus("Pending");
        return repo.save(c);
    }

    public Complaint resolve(Long id) {
        Complaint c = repo.findById(id).orElseThrow();
        c.setStatus("Resolved");
        return repo.save(c);
    }
}