package com.stage.platform.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "conventions")
@Data
public class Convention {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroConvention;
    private String encadrant;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;
    private String pdfPath;
    private LocalDateTime dateGeneration;

    @OneToOne
    @JoinColumn(name = "application_id")
    private Application application;

    @PrePersist
    protected void onCreate() {
        dateGeneration = LocalDateTime.now();
        numeroConvention = "CONV-" + System.currentTimeMillis();
    }
}