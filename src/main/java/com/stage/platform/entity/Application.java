package com.stage.platform.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
@Data
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "offer_id")
    private InternshipOffer offer;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status = ApplicationStatus.EN_ATTENTE;

    private LocalDateTime dateCandidature;
    private String commentairesAdmin;

    @OneToOne(mappedBy = "application", cascade = CascadeType.ALL)
    private Convention convention;

    @PrePersist
    protected void onCreate() {
        dateCandidature = LocalDateTime.now();
    }
}

enum ApplicationStatus {
    EN_ATTENTE, ACCEPTEE, REFUSEE
}