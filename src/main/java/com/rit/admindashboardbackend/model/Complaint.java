package com.rit.admindashboardbackend.model;
import jakarta.persistence.*;
        import lombok.Data;

@Entity
@Data
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String regNo;
    private String phone;
    private String issue;
    private String status; // Pending / Resolved
}