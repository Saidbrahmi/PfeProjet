package com.pfe.Docare.Entite;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity

public class Ordonnance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descriptionOrd;
    private LocalDate dateEmission;


    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "medecin_id")
    private Medecin medecin;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id")
    private Patient patient;

    // Pharmacie est optionnelle : la pharmacie qui a délivré l'ordonnance (null si pas encore délivrée)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pharmacie_id")
    private Pharmacie pharmacie;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescriptionOrd() {
        return descriptionOrd;
    }

    public void setDescriptionOrd(String descriptionOrd) {
        this.descriptionOrd = descriptionOrd;
    }

    public LocalDate getDateEmission() {
        return dateEmission;
    }

    public void setDateEmission(LocalDate dateEmission) {
        this.dateEmission = dateEmission;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Pharmacie getPharmacie() {
        return pharmacie;
    }

    public void setPharmacie(Pharmacie pharmacie) {
        this.pharmacie = pharmacie;
    }
}
