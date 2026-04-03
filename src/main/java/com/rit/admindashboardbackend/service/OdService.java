package com.rit.admindashboardbackend.service;

import com.rit.admindashboardbackend.model.ODRequest;
import com.rit.admindashboardbackend.repository.ODRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ODService {

    @Autowired
    private ODRequestRepository repo;

    public List<ODRequest> getAll() {
        return repo.findAll();
    }

    public ODRequest add(ODRequest r) {
        r.setStatus("Pending");
        return repo.save(r);
    }

    public ODRequest approve(Long id) {
        ODRequest r = repo.findById(id).orElseThrow();
        r.setStatus("Approved");
        return repo.save(r);
    }

    public ODRequest reject(Long id) {
        ODRequest r = repo.findById(id).orElseThrow();
        r.setStatus("Rejected");
        return repo.save(r);
    }
}