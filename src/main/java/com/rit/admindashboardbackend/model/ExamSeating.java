package com.rit.admindashboardbackend.model;
import jakarta.persistence.*;
        import lombok.Data;

@Entity
@Data
public class ExamSeating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String hall;
    private int seatNo;
}