package com.rit.admindashboardbackend.service;

import com.rit.admindashboardbackend.model.Notification;
import com.rit.admindashboardbackend.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository repo;

    public List<Notification> getAll() {
        return repo.findAll();
    }

    public Notification add(Notification n) {
        return repo.save(n);
    }
}