package com.pfe.Docare.Entite;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity

public class JourOff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private LocalDate dateOff;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "medecin_id", nullable = false)
    private Medecin medecin;

    // Constructeur par défaut obligatoire pour JPA
    public JourOff() {}

    // Constructeur pratique
    public JourOff(LocalDate dateOff, Medecin medecin) {
        this.dateOff = dateOff;
        this.medecin = medecin;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDateOff() {
        return dateOff;
    }

    public void setDateOff(LocalDate dateOff) {
        this.dateOff = dateOff;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }
}