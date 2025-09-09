package com.pfe.Docare.Repositorie;

import com.pfe.Docare.Entite.Medecin;
import com.pfe.Docare.Entite.Rendezvous;
import com.pfe.Docare.Entite.StatutRendezVous;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;


public interface RendezvousRepositorie extends JpaRepository<Rendezvous,Long> {

    List<Rendezvous> findByMedecinId(Long medecinId);

    List<Rendezvous> findByMedecinIdAndDateHeureBetween(Long medecinId, LocalDateTime start, LocalDateTime end);

    boolean existsByMedecinIdAndDateHeure(Long medecinId, LocalDateTime dateHeure);

    List<Rendezvous> findByPatientId(Long patientId);

    List<Rendezvous> findByMedecinIdAndDateHeureBetweenAndStatutRendezVous(Long medecinId, LocalDateTime start, LocalDateTime end, StatutRendezVous statut);

    List<Rendezvous> findByMedecinIdAndStatut(Long medecinId, String statut);

    Optional<Rendezvous> findByMedecinIdAndDateHeure(Long medecinId, LocalDateTime dateHeure);

    Optional<Rendezvous> findByMedecinAndDateHeure(Medecin medecin, LocalDateTime dateHeure);
}

