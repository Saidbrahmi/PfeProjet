package com.pfe.Docare.Service;

import com.pfe.Docare.Dto.CreneauDTO;
import com.pfe.Docare.Entite.Rendezvous;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public interface RendezvousService {
    Rendezvous creerRendezVous(Long medecinId, Long patientId, String modeConsultation, LocalDateTime dateHeure);
    Rendezvous payerRendezVous(Long id); List<CreneauDTO> genererCreneauxPourMedecin(Long medecinId, LocalDate parse);
    List<Rendezvous> listerCreneauxDisponibles(Long medecinId, LocalDate date);
    void annulerRendezVous(Long rendezvousId);
    List<Rendezvous> listerRendezVousParMedecin(Long medecinId, LocalDate date);
    List<Rendezvous> listerRendezVousParPatient(Long patientId);
   // void bloquerCreneau(Long rendezvousId);
    List<CreneauDTO> listerCreneauxDisponiblesDTO(Long medecinId, LocalDate date);
    List<Rendezvous> afficherRendezvousByMedecinId(Long medecinId);
    List<Rendezvous> getRendezVousByMedecinAndStatut(Long medecinId, String status);


   void bloquerJournee(Long medecinId, LocalDate date);

    void bloquerCreneauParDate(Long medecinId, LocalDateTime dateHeure);



}

