package com.pfe.Docare.RestController;


import com.pfe.Docare.Dto.CreneauDTO;
import com.pfe.Docare.Entite.Rendezvous;
import com.pfe.Docare.Service.RendezvousService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/rendezvous")
@CrossOrigin(origins = "*")

public class RendezvousRestController {
    @Autowired
    private RendezvousService rendezvousService;
    // Générer les créneaux d’un médecin pour une date donnée
    @PostMapping("/medecin/{medecinId}/generer/{date}")
    public List<CreneauDTO> genererCreneaux(
            @PathVariable Long medecinId,
            @PathVariable String date) {
        return rendezvousService.genererCreneauxPourMedecin(medecinId, LocalDate.parse(date));
    }

    // Créer un rendez-vous
    @PostMapping("/creer")
    public Rendezvous creerRendezVous(
            @RequestParam Long medecinId,
            @RequestParam Long patientId,
            @RequestParam String modeConsultation,
            @RequestParam String dateHeure) {
        return rendezvousService.creerRendezVous(
                medecinId,
                patientId,
                modeConsultation,
                LocalDateTime.parse(dateHeure)
        );
    }

    // Payer un rendez-vous
    @PutMapping("/{id}/payer")
    public Rendezvous payerRendezVous(@PathVariable Long id) {
        return rendezvousService.payerRendezVous(id);
    }

    @GetMapping("/medecin/{medecinId}/disponibles/{date}")
    public List<Rendezvous> getCreneauxDisponibles(
            @PathVariable Long medecinId,
            @PathVariable String date) {
        return rendezvousService.listerCreneauxDisponibles(medecinId, LocalDate.parse(date));
    }
    @PutMapping("/{id}/annuler")
    public void annulerRendezVous(@PathVariable Long id) {
        rendezvousService.annulerRendezVous(id);
    }
    @GetMapping("/medecin/{medecinId}/{date}")
    public List<Rendezvous> getRendezVousParMedecin(
            @PathVariable Long medecinId,
            @PathVariable String date) {
        return rendezvousService.listerRendezVousParMedecin(medecinId, LocalDate.parse(date));
    }
    @GetMapping("/patient/{patientId}")
    public List<Rendezvous> getRendezVousParPatient(@PathVariable Long patientId) {
        return rendezvousService.listerRendezVousParPatient(patientId);
    }

    @GetMapping("/medecin/{medecinId}/creneaux/{date}")
    public List<CreneauDTO> getCreneaux(
            @PathVariable Long medecinId,
            @PathVariable String date) {
        return rendezvousService.listerCreneauxDisponiblesDTO(medecinId, LocalDate.parse(date));
    }

    @GetMapping("/medecin/{medecinId}")
    public ResponseEntity<List<Rendezvous>> getRendevouzByMedecin(@PathVariable Long medecinId){
        return ResponseEntity.ok(rendezvousService.afficherRendezvousByMedecinId(medecinId));
    }

    @PostMapping("/bloquer-journee")
    public ResponseEntity<String> bloquerJournee(
            @RequestParam Long medecinId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        rendezvousService.bloquerJournee(medecinId, date);
        return ResponseEntity.ok("Journée bloquée avec succès");
    }
    @PostMapping("/{medecinId}/bloquer")
    public void bloquerCreneauParDate(@PathVariable Long medecinId, @RequestBody CreneauRequest request) {
        LocalDateTime dateHeure = LocalDateTime.parse(request.getDateHeure());
        rendezvousService.bloquerCreneauParDate(medecinId, dateHeure);
    }
    // ✅ Classe interne
    public static class CreneauRequest {
        private String dateHeure;

        public String getDateHeure() { return dateHeure; }
        public void setDateHeure(String dateHeure) { this.dateHeure = dateHeure; }
    }

}
