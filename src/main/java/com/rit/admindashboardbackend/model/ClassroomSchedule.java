package com.rit.admindashboardbackend.model;
import jakarta.persistence.*;
        import lombok.Data;

@Entity
@Data
public class ClassroomSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String className;
    private String room;
    private String time;
}