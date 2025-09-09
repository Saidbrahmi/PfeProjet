package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Ordonnance;

import java.util.List;

public interface OrdonnanceService {


    Ordonnance ajouterOrdonnance(Long medecinId, Long patientId, Ordonnance ordonnance);
    Ordonnance modifierOrdonnanceByPharmacie(Long ordonnanceId, Long pharmacieId, Long patientId, String traitement);

    List<Ordonnance> afficherOrdonnances();
    List<Ordonnance> afficherOrdonnancesByMedecin(Long medecinId);
    List<Ordonnance> afficherOrdonnancesByPharmacie(Long pharmacieId);
    List<Ordonnance> afficherOrdonnancesByPatient(Long patientId);

    void deleteOrdonnance(Long id);
    Ordonnance choisirPharmacie(Long ordonnanceId, Long pharmacieId);
}
