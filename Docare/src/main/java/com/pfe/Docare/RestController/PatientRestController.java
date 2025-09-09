package com.pfe.Docare.RestController;


import com.pfe.Docare.Entite.Medecin;
import com.pfe.Docare.Entite.Patient;
import com.pfe.Docare.Repositorie.PatientRepositorie;
import com.pfe.Docare.Service.NotificationService;
import com.pfe.Docare.Service.PatientService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping(value = "/patient")
@CrossOrigin("*")

public class PatientRestController {

    @Autowired
    PatientService patientService;
    @Autowired
    PatientRepositorie patientRepositorie;
    @Autowired
    NotificationService notificationService;
    private BCryptPasswordEncoder bCryptPasswordEncoder =new BCryptPasswordEncoder();
    // ➕ Ajouter un patient
    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<?> ajouterPatient(@RequestBody Patient patient) {
        HashMap<String, Object> reponse = new HashMap<>();
        try {
            Patient nouveauPatient = patientService.ajouterPatient(patient);
            return ResponseEntity.status(HttpStatus.CREATED).body(nouveauPatient);
        } catch (Exception e) {
            reponse.put("erreur", "Impossible d'ajouter le patient : " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(reponse);
        }
    }


    @RequestMapping(method = RequestMethod.GET)
    public List<Patient> afficherPatients() {
        return patientService.afficherPatient();
    }


    @RequestMapping(method = RequestMethod.GET, value = "/{id}")
    public Optional<Patient> afficherPatientById(@PathVariable("id") Long id) {
        return patientService.afficherPatientById(id);
    }


    @RequestMapping(method = RequestMethod.PUT, value = "/{id}")
    public Patient modifierPatient(@RequestBody Patient patientModifie, @PathVariable("id") Long id) {
        return patientService.modifierPatient(patientModifie, id);
    }


    @RequestMapping(method = RequestMethod.DELETE, value = "/{id}")
    public void supprimerPatient(@PathVariable("id") Long id) {
        patientService.supprimerPatient(id);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String,Object>>LoginPatient(@RequestBody Patient patient){
        HashMap<String,Object> Reponce=new HashMap<>();
        Patient userForm =patientRepositorie.findPatientByEmail(patient.getEmail());
        if (userForm==null){
            Reponce.put("give me message","remplire votre champs");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Reponce);

        }
        else {
            boolean compare = this.bCryptPasswordEncoder.matches(patient.getMp(), userForm.getMp());
            if (!compare){
                Reponce.put("give me message","mots de passe incorecte");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Reponce);

            }else{
                if (!userForm.isActive()) {
                    Reponce.put("give me message", "Votre compte n'a pas encore été activé par l'administrateur.");
                    return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Reponce);
                }
                String token= Jwts.builder()
                        .claim("data", userForm)
                        .signWith(SignatureAlgorithm.HS256, "SECRET")
                        .compact();
                Reponce.put("token", token);
                //   Reponce.put("role", userForm.getRole());
                return ResponseEntity.status(HttpStatus.OK).body(Reponce);
            }
        }

    }


    @PostMapping("/register")
    public ResponseEntity<?> registerPatient(@RequestBody Patient patient) {
        // Vérification mot de passe non vide
        if (patient.getMp() == null || patient.getMp().isEmpty()) {
            return ResponseEntity.badRequest().body("Mot de passe obligatoire");
        }

        // Vérifie si l'email existe déjà
        Patient existing = patientRepositorie.findPatientByEmail(patient.getEmail());
        if (existing != null) {
            return ResponseEntity.badRequest().body("Email déjà utilisé !");
        }

        // Encode le mot de passe
        patient.setMp(bCryptPasswordEncoder.encode(patient.getMp()));

        // Désactiver le compte par défaut
        patient.setActive(false);

        // Sauvegarder le patient
        Patient savedPatient = patientRepositorie.save(patient);

        // Créer une notification pour l'admin
        notificationService.createNotification(
                "Nouvelle demande d'inscription Patient : " + patient.getEmail(),
                "PATIENT"
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(savedPatient);
    }


}


