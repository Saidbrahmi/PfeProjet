package com.pfe.Docare.RestController;

import com.pfe.Docare.Entite.Ordonnance;
import com.pfe.Docare.Service.OrdonnanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/ordonnance")
@CrossOrigin("*")
public class OrdonnanceRestController {

    @Autowired
    private OrdonnanceService ordonnanceService;

    // === 1. Ajouter une ordonnance ===
    @PostMapping("/medecin/{medecinId}/patient/{patientId}")
    public ResponseEntity<Ordonnance> ajouterOrdonnance(
            @PathVariable Long medecinId,
            @PathVariable Long patientId,
            @RequestBody Ordonnance ordonnance
    ) {
        Ordonnance created = ordonnanceService.ajouterOrdonnance(medecinId, patientId, ordonnance);
        return ResponseEntity.ok(created);
    }

    // === 2. Modifier une ordonnance par la pharmacie ===
    @PutMapping("/modifier-pharmacie")
    public Ordonnance modifierOrdonnanceByPharmacie(@RequestParam Long ordonnanceId,
                                                    @RequestParam Long pharmacieId,
                                                    @RequestParam Long patientId,
                                                    @RequestParam String traitement) {
        return ordonnanceService.modifierOrdonnanceByPharmacie(ordonnanceId, pharmacieId, patientId, traitement);
    }

    // === 3. Afficher toutes les ordonnances ===
    @GetMapping("/all")
    public List<Ordonnance> afficherOrdonnances() {
        return ordonnanceService.afficherOrdonnances();
    }

    // === 4. Afficher ordonnances par médecin ===
    @GetMapping("/medecin/{medecinId}")
    public List<Ordonnance> afficherOrdonnancesByMedecin(@PathVariable Long medecinId) {
        return ordonnanceService.afficherOrdonnancesByMedecin(medecinId);
    }

    // === 5. Afficher ordonnances par pharmacie ===
    @GetMapping("/pharmacie/{pharmacieId}")
    public List<Ordonnance> afficherOrdonnancesByPharmacie(@PathVariable Long pharmacieId) {
        return ordonnanceService.afficherOrdonnancesByPharmacie(pharmacieId);
    }

    // === 6. Afficher ordonnances par patient ===
    @GetMapping("/patient/{patientId}")
    public List<Ordonnance> afficherOrdonnancesByPatient(@PathVariable Long patientId) {
        return ordonnanceService.afficherOrdonnancesByPatient(patientId);
    }

    // === 7. Supprimer une ordonnance ===
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteOrdonnance(@PathVariable Long id) {
        ordonnanceService.deleteOrdonnance(id);
        return ResponseEntity.ok(Map.of("message", "Ordonnance supprimée avec succès"));
    }



    // === 8. Choisir une pharmacie pour l’ordonnance ===
    @PutMapping("/choisir-pharmacie")
    public Ordonnance choisirPharmacie(@RequestParam Long ordonnanceId, @RequestParam Long pharmacieId) {
        return ordonnanceService.choisirPharmacie(ordonnanceId, pharmacieId);
    }
}

