package com.pfe.Docare.Entite;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity

public class Rendezvous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private LocalDateTime dateHeure;
    private boolean enLigne = false;

    private String lienVisio;
    @Column(name = "paiement_effectue", nullable = false)
    private boolean paiementEffectue = false;
    public String getLienConsultation() {
        return lienConsultation;
    }

    public void setLienConsultation(String lienConsultation) {
        this.lienConsultation = lienConsultation;
    }

    private String lienConsultation;
    private String statut;



    @Enumerated(EnumType.STRING)
    @Column(name = "statut_rendez_vous", length = 20)
    private StatutRendezVous statutRendezVous;
    @Enumerated(EnumType.STRING)

    private ModeConsultation modeConsultation;
    @Column(nullable = false)
    private boolean estPaye = false;

    @Column(name = "est_reserve", nullable = false)
    private boolean estReserve = false; // valeur par défaut

    public boolean isEstReserve() {
        return estReserve;
    }

    public void setEstReserve(boolean estReserve) {
        this.estReserve = estReserve;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getDateHeure() {
        return dateHeure;
    }

    public void setDateHeure(LocalDateTime dateHeure) {
        this.dateHeure = dateHeure;
    }

    public String getLienVisio() {
        return lienVisio;
    }

    public void setLienVisio(String lienVisio) {
        this.lienVisio = lienVisio;
    }

    public boolean isPaiementEffectue() {
        return paiementEffectue;
    }

    public void setPaiementEffectue(boolean paiementEffectue) {
        this.paiementEffectue = paiementEffectue;
    }

    public StatutRendezVous getStatutRendezVous() {
        return statutRendezVous;
    }


    public boolean isEnLigne() {
        return enLigne;
    }

    public void setEnLigne(boolean enLigne) {
        this.enLigne = enLigne;
    }

    public void setStatutRendezVous(StatutRendezVous statutRendezVous) {
        this.statutRendezVous = statutRendezVous;
    }

    public ModeConsultation getModeConsultation() {
        return modeConsultation;
    }

    public void setModeConsultation(ModeConsultation modeConsultation) {
        this.modeConsultation = modeConsultation;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }

    @ManyToOne
    @JoinColumn(name = "medecin_id")
    private Medecin medecin;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;
    public boolean isEstPaye() { return estPaye; }
    public void setEstPaye(boolean estPaye) { this.estPaye = estPaye; }


}
