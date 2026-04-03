package com.rit.admindashboardbackend.service;

import com.rit.admindashboardbackend.model.LeaveRequest;
import com.rit.admindashboardbackend.repository.LeaveRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveService {

    @Autowired
    private LeaveRequestRepository repo;

    public List<LeaveRequest> getAll() {
        return repo.findAll();
    }

    public LeaveRequest add(LeaveRequest r) {
        r.setStatus("Pending");
        return repo.save(r);
    }

    public LeaveRequest approve(Long id) {
        LeaveRequest r = repo.findById(id).orElseThrow();
        r.setStatus("Approved");
        return repo.save(r);
    }

    public LeaveRequest reject(Long id) {
        LeaveRequest r = repo.findById(id).orElseThrow();
        r.setStatus("Rejected");
        return repo.save(r);
    }
}