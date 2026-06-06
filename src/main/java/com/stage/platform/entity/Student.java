package com.stage.platform.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "students")
@Data
@EqualsAndHashCode(callSuper = true)
public class Student extends User {

    private String adresse;
    private String specialite;
    private String niveauEtude;

    @Column(columnDefinition = "LONGTEXT")
    private String photo;

    private String cvPath;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id")
    private User user;
}