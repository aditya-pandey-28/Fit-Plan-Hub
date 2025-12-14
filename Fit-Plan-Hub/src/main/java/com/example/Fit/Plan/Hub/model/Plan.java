package com.example.Fit.Plan.Hub.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Plan {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private Double price;
    private Integer durationDays;

    @Column(length = 2000)
    private String routineDetails;

    @ManyToOne
    private User trainer;
}
