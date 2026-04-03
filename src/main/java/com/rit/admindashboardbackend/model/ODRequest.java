package com.rit.admindashboardbackend.model;


import jakarta.persistence.*;
        import lombok.Data;

@Entity
@Data
public class ODRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String regNo;
    private String reason;
    private String status; // Pending / Approved / Rejected
}