package com.pfe.Docare.Entite;

import jakarta.persistence.*;

@Entity
@Table(name = "analyse")
public class Analyse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id")
    private Patient patient;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "medecin_id")
    private Medecin medecin;
    
    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String testMedecin;
    
    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String testLabo;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "laboratoire_id")
    private Laboratoire laboratoire;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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


    public String getTestMedecin() {
        return testMedecin;
    }

    public void setTestMedecin(String testMedecin) {
        this.testMedecin = testMedecin;
    }

    public String getTestLabo() {
        return testLabo;
    }

    public void setTestLabo(String testLabo) {
        this.testLabo = testLabo;
    }

    public Laboratoire getLaboratoire() {
        return laboratoire;
    }

    public void setLaboratoire(Laboratoire laboratoire) {
        this.laboratoire = laboratoire;
    }


}
