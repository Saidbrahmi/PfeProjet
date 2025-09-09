package com.pfe.Docare.Repositorie;

import com.pfe.Docare.Entite.Ordonnance;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrdonnanceRepositorie extends JpaRepository<Ordonnance,Long> {
    List<Ordonnance> findByMedecinId(Long medecinId);

    List<Ordonnance> findByPharmacieId(Long pharmacieId);

    List<Ordonnance> findByPatientId(Long patientId);
}
