package com.pfe.Docare.RestController;

import com.pfe.Docare.Entite.*;
import com.pfe.Docare.Repositorie.*;
import com.pfe.Docare.Service.AdmineService;
import com.pfe.Docare.Service.EmailService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping(value = "/admin")
@CrossOrigin("*")

public class AdmineRestController {
    @Autowired
    AdmineService admineService;
    @Autowired
    PatientRepositorie patientRepositorie;
    @Autowired
    MedecinRepositorie medecinRepositorie;
    @Autowired
    LaboratoireRepositorie laboratoireRepositorie;
    @Autowired
    PharmacieRepositorie pharmacieRepositorie;
    @Autowired
    private EmailService emailService;
    private BCryptPasswordEncoder bCryptPasswordEncoder =new BCryptPasswordEncoder();
    @Autowired
    AdmineRepositorie admineRepositorie;
    @RequestMapping(method = RequestMethod.POST)
    ResponseEntity<?> ajouterAdmine(@RequestBody Admine admine){
        HashMap<String,Object> Reponce=new HashMap<>();
        if (admineRepositorie.existsByEmail(admine.getEmail()))
        {
            Reponce.put("give me message","email existe deja");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Reponce);
        } else {
            admine.setMp(this.bCryptPasswordEncoder.encode(admine.getMp()));
            Admine user=admineRepositorie.save(admine);
            return ResponseEntity.status(HttpStatus.CREATED).body(user);
        }

    }


    @RequestMapping(method = RequestMethod.GET)
    public List<Admine>afficherAdmin(){
        return admineService.afficherAdmine();
    }


    @RequestMapping(method = RequestMethod.DELETE,value = "/{id}")
    public void supprimeAdmine(@PathVariable("id") Long id) {
        admineService.suprimerAdmine(id);
    }

    @RequestMapping(method = RequestMethod.GET,value = "/{id}")
    public Optional<Admine> afficheAdmineById(@PathVariable("id") Long id)
    {
        return admineService.afficherAdmineById(id);
    }

    @RequestMapping(method = RequestMethod.PUT, value = "/{id}")
    public Admine modifierAdmine(@RequestBody Admine admineModifie, @PathVariable("id") Long id) {
        return admineService.modifierAdmine(admineModifie, id);

    }


    @PostMapping("/register")
    public ResponseEntity<?> registerAdmin(@RequestBody Admine admin) {
        // Vérification mot de passe non vide
        if (admin.getMp() == null || admin.getMp().isEmpty()) {
            return ResponseEntity.badRequest().body("Mot de passe obligatoire");
        }

        // Vérifie si l'email existe déjà
        Admine existing = admineRepositorie.findAdmineByEmail(admin.getEmail());
        if (existing != null) {
            return ResponseEntity.badRequest().body("Email déjà utilisé !");
        }

        // Encode le mot de passe
        admin.setMp(bCryptPasswordEncoder.encode(admin.getMp()));

        // Sauvegarde et retourne le medecin
        Admine savedAdmin = admineRepositorie.save(admin);

        return ResponseEntity.ok(savedAdmin);
    }



    @PostMapping("/login")
    public ResponseEntity<Map<String,Object>>loginAdmine(@RequestBody Admine admine){
        HashMap<String,Object> Reponce=new HashMap<>();
        Admine userForm =admineRepositorie.findAdmineByEmail(admine.getEmail());
        if (userForm==null){
            Reponce.put("give me message","remplire votre champs");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Reponce);

        }
        else {
            boolean compare = this.bCryptPasswordEncoder.matches(admine.getMp(), userForm.getMp());
          if (!compare){
              Reponce.put("give me message","mots de passe incorecte");
              return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Reponce);

          }else{
              String token= Jwts.builder()
                      .claim("data", userForm)
                      .signWith(SignatureAlgorithm.HS256, "SECRET")
                      .compact();
              Reponce.put("token", token);
              Reponce.put("role", userForm.getRole());
              return ResponseEntity.status(HttpStatus.OK).body(Reponce);
          }
        }

    }


    @PutMapping("/{type}/{id}")
    public ResponseEntity<?> activateAccount(@PathVariable String type, @PathVariable Long id) {
        switch (type.toLowerCase()) {
            case "patient":
                Patient patient = patientRepositorie.findById(id).orElseThrow();
                patient.setActive(true);
                patientRepositorie.save(patient);
                emailService.sendEmail(
                        patient.getEmail(),
                        "Votre compte a été activé",
                        "Bonjour " + patient.getNom() + ", votre compte Patient a été validé par l'admin."
                );
                break;

            case "medecin":
                Medecin medecin = medecinRepositorie.findById(id).orElseThrow();
                medecin.setActive(true);
                medecinRepositorie.save(medecin);
                emailService.sendEmail(
                        medecin.getEmail(),
                        "Votre compte a été activé",
                        "Bonjour Dr " + medecin.getNom() + ", votre compte Médecin a été validé."
                );
                break;

            case "laboratoire":
                Laboratoire lab = laboratoireRepositorie.findById(id).orElseThrow();
                lab.setActive(true);
                laboratoireRepositorie.save(lab);
                emailService.sendEmail(
                        lab.getEmail(),
                        "Votre compte a été activé",
                        "Bonjour " + lab.getNom() + ", votre compte Laboratoire a été validé."
                );
                break;

            case "pharmacie":
                Pharmacie pharmacie = pharmacieRepositorie.findById(id).orElseThrow();
                pharmacie.setActive(true);
                pharmacieRepositorie.save(pharmacie);
                emailService.sendEmail(
                        pharmacie.getEmail(),
                        "Votre compte a été activé",
                        "Bonjour " + pharmacie.getNom() + ", votre compte Pharmacie a été validé."
                );
                break;

            default:
                return ResponseEntity.badRequest().body("Type d'utilisateur inconnu !");
        }

        return ResponseEntity.ok("Compte activé avec succès");
    }
}
