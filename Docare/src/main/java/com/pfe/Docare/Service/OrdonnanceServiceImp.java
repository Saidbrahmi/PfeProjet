package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Medecin;
import com.pfe.Docare.Entite.Ordonnance;
import com.pfe.Docare.Entite.Patient;
import com.pfe.Docare.Entite.Pharmacie;
import com.pfe.Docare.Repositorie.MedecinRepositorie;
import com.pfe.Docare.Repositorie.OrdonnanceRepositorie;
import com.pfe.Docare.Repositorie.PatientRepositorie;
import com.pfe.Docare.Repositorie.PharmacieRepositorie;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service

public class OrdonnanceServiceImp implements OrdonnanceService {

    @Autowired
    MedecinRepositorie medecinRepositorie;
    @Autowired
    PatientRepositorie patientRepositorie;
    @Autowired
    OrdonnanceRepositorie ordonnanceRepositorie;
    @Autowired
    PharmacieRepositorie pharmacieRepositorie;

    @Override
    public Ordonnance ajouterOrdonnance(Long medecinId, Long patientId, Ordonnance ordonnance) {
        Medecin medecin = medecinRepositorie.findById(medecinId)
                .orElseThrow(() -> new EntityNotFoundException("Médecin introuvable"));
        Patient patient = patientRepositorie.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable"));

        ordonnance.setMedecin(medecin);
        ordonnance.setPatient(patient);
        ordonnance.setDateEmission(LocalDate.now());

        return ordonnanceRepositorie.save(ordonnance);
    }

    @Override
    public Ordonnance modifierOrdonnanceByPharmacie(Long ordonnanceId, Long pharmacieId, Long patientId, String traitement) {
        Ordonnance ordonnance = ordonnanceRepositorie.findById(ordonnanceId)
                .orElseThrow(() -> new EntityNotFoundException("Ordonnance introuvable"));
        Pharmacie pharmacie = pharmacieRepositorie.findById(pharmacieId)
                .orElseThrow(() -> new EntityNotFoundException("Pharmacie introuvable"));
        Patient patient = patientRepositorie.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient introuvable"));

        ordonnance.setPharmacie(pharmacie);
        ordonnance.setPatient(patient);
        ordonnance.setDescriptionOrd(traitement);
        ordonnance.setDateEmission(LocalDate.now());

        return ordonnanceRepositorie.save(ordonnance);
    }

    @Override
    public List<Ordonnance> afficherOrdonnances() {
        return ordonnanceRepositorie.findAll();
    }

    @Override
    public List<Ordonnance> afficherOrdonnancesByMedecin(Long medecinId) {
        return ordonnanceRepositorie.findByMedecinId(medecinId);
    }

    @Override
    public List<Ordonnance> afficherOrdonnancesByPharmacie(Long pharmacieId) {
        return ordonnanceRepositorie.findByPharmacieId(pharmacieId);
    }

    @Override
    public List<Ordonnance> afficherOrdonnancesByPatient(Long patientId) {
        return ordonnanceRepositorie.findByPatientId(patientId);
    }

    @Override
    public void deleteOrdonnance(Long id) {
        if (!ordonnanceRepositorie.existsById(id)) {
            throw new EntityNotFoundException("Ordonnance introuvable avec id " + id);
        }
        ordonnanceRepositorie.deleteById(id);
    }

    @Override
    public Ordonnance choisirPharmacie(Long ordonnanceId, Long pharmacieId) {
        Ordonnance ordonnance = ordonnanceRepositorie.findById(ordonnanceId)
                .orElseThrow(() -> new EntityNotFoundException("Ordonnance introuvable"));
        Pharmacie pharmacie = pharmacieRepositorie.findById(pharmacieId)
                .orElseThrow(() -> new EntityNotFoundException("Pharmacie introuvable"));

        ordonnance.setPharmacie(pharmacie);

        return ordonnanceRepositorie.save(ordonnance);
    }
}
