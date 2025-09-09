package com.pfe.Docare.RestController;

import com.pfe.Docare.Entite.Analyse;
import com.pfe.Docare.Service.AnalyseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/analyse")
@CrossOrigin("*")
public class AnalyseRestController {
    @Autowired
    AnalyseService analyseService;
    @PostMapping("/medecin/{medecinId}/patient/{patientId}")
    public ResponseEntity<Analyse> ajouterAnalyse(
            @PathVariable Long medecinId,
            @PathVariable Long patientId,
            @RequestBody Analyse analyse
    ){
        Analyse Created=analyseService.ajouterAnalyse(medecinId,patientId,analyse);
        return ResponseEntity.ok(Created);
    }


    // === 2. Modifier une analyse par le laboratoire ===
    @PutMapping("/modifier-labo")
    public Analyse modifierAnalyseByLabo(@RequestParam Long analyseId,
                                         @RequestParam Long laboratoireId,
                                         @RequestParam Long patientId,
                                         @RequestParam String testLabo) {
        return analyseService.modifierAnalyseByLabo(analyseId, laboratoireId, patientId, testLabo);
    }


    // === 3. Afficher toutes les analyses ===
    @GetMapping("/all")
    public List<Analyse> afficherAnalyses() {
        return analyseService.afficherAnalyse();
    }

    // === 4. Afficher analyses par médecin ===
    @GetMapping("/medecin/{medecinId}")
    public List<Analyse> afficherAnalyseByMedecin(@PathVariable Long medecinId) {
        return analyseService.afficherAnalyseByMedecin(medecinId);
    }

    // === 5. Afficher analyses par laboratoire ===
    @GetMapping("/labo/{laboratoireId}")
    public List<Analyse> afficherAnalyseByLabo(@PathVariable Long laboratoireId) {
        return analyseService.afficherAnalyseByLabo(laboratoireId);
    }

    // === 6. Afficher analyses par patient ===
    @GetMapping("/patient/{patientId}")
    public List<Analyse> afficherAnalyseByPatient(@PathVariable Long patientId) {
        return analyseService.afficherAnalyseByPatinet(patientId);
    }

    // === 7. Supprimer une analyse ===
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteAnalyse(@PathVariable Long id) {
        analyseService.deleteAnalyse(id);
        return ResponseEntity.ok(Map.of("message", "Analyse supprimée avec succès"));
    }
    @PutMapping("/choisir-labo")
    public Analyse choisirLaboratoire(@RequestParam Long analyseId, @RequestParam Long laboratoireId) {
        return analyseService.choisirLaboratoire(analyseId, laboratoireId);
    }
}
