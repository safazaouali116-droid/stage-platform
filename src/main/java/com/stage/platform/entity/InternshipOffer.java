package com.stage.platform.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "internship_offers")
@Data
public class InternshipOffer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String competencesRequises;

    private LocalDateTime datePublication;
    private LocalDateTime dateLimite;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    private boolean active = true;

    @PrePersist
    protected void onCreate() {
        datePublication = LocalDateTime.now();
    }
}