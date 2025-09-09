package com.pfe.Docare.RestController;

import com.pfe.Docare.Entite.Laboratoire;
import com.pfe.Docare.Entite.Patient;
import com.pfe.Docare.Entite.Pharmacie;
import com.pfe.Docare.Repositorie.LaboratoireRepositorie;
import com.pfe.Docare.Service.LaboratoireService;
import com.pfe.Docare.Service.NotificationService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping(value="/laboratoire")
@CrossOrigin("*")

public class LaboratoireRestController {


    @Autowired
    private LaboratoireService laboratoireService;

    @Autowired
    private LaboratoireRepositorie laboratoireRepositorie;
    @Autowired
    NotificationService notificationService;

    private static final String UPLOAD_DIRECTORY = System.getProperty("user.dir") + "/uploads/";

    private BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

    @PostMapping
    public ResponseEntity<?> ajouterLaboratoire(
            @RequestParam("nom") String nom,
            @RequestParam("prenom") String prenom,
            @RequestParam("email") String email,
            @RequestParam("mp") String mp,
            @RequestParam("adress") String adress,
            @RequestParam("telephone") Long telephone,
            @RequestParam("img") MultipartFile img
    ) throws IOException {
        Map<String, Object> response = new HashMap<>();

        if (laboratoireRepositorie.existsByEmail(email)) {
            response.put("message", "Email déjà utilisé");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }

        String fileName = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + "_" + img.getOriginalFilename();
        File uploadDir = new File(UPLOAD_DIRECTORY);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        Path filePath = Paths.get(UPLOAD_DIRECTORY + fileName);
        Files.write(filePath, img.getBytes());

        Laboratoire laboratoire = new Laboratoire();
        laboratoire.setNom(nom);

        laboratoire.setEmail(email);
        laboratoire.setMp(bCryptPasswordEncoder.encode(mp));
        laboratoire.setAdress(adress);
        laboratoire.setTelephone(telephone);
        laboratoire.setImg(fileName);

        Laboratoire saved = laboratoireService.ajouterLaboratoire(laboratoire);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> modifierLaboratoire(
            @PathVariable Long id,
            @RequestParam("nom") String nom,
            @RequestParam("prenom") String prenom,
            @RequestParam("email") String email,
            @RequestParam("mp") String mp,
            @RequestParam("adress") String adress,
            @RequestParam("telephone") Long telephone,
            @RequestParam(value = "img", required = false) MultipartFile img
    ) throws IOException {
        Optional<Laboratoire> optional = laboratoireService.findLaboratoireById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Laboratoire non trouvé");
        }

        Laboratoire lab = optional.get();
        lab.setNom(nom);

        lab.setEmail(email);
        lab.setMp(bCryptPasswordEncoder.encode(mp));
        lab.setAdress(adress);
        lab.setTelephone(telephone);

        if (img != null && !img.isEmpty()) {
            String fileName = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + "_" + img.getOriginalFilename();
            Path filePath = Paths.get(UPLOAD_DIRECTORY + fileName);
            Files.write(filePath, img.getBytes());
            lab.setImg(fileName);
        }

        Laboratoire updated = laboratoireService.ajouterLaboratoire(lab);
        return ResponseEntity.ok(updated);
    }

    @GetMapping
    public List<Laboratoire> afficherTout() {
        return laboratoireService.afficherLaboratoire();
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimer(@PathVariable Long id) {
        laboratoireService.supprimerLaboratoire(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Patient patient) {
        Map<String, Object> response = new HashMap<>();
        Laboratoire user = laboratoireRepositorie.findByEmail(patient.getEmail());

        if (user == null) {
            response.put("message", "Email introuvable");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        boolean match = bCryptPasswordEncoder.matches(patient.getMp(), user.getMp());
        if (!match) {
            response.put("message", "Mot de passe incorrect");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
        if (!user.isActive()) {
            response.put("message", "Votre compte n'a pas encore été activé par l'administrateur.");
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
        }

        String token = Jwts.builder()
                .claim("data", user)
                .signWith(SignatureAlgorithm.HS256, "SECRET")
                .compact();

        response.put("token", token);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerLaboratoire(
            @RequestParam("nom") String nom,

            @RequestParam("email") String email,
            @RequestParam("mp") String mp,
            @RequestParam("adress") String adress,
            @RequestParam("telephone") Long telephone,
            @RequestParam("img") MultipartFile img
    ) {
        Map<String, Object> response = new HashMap<>();

        // Vérifier si l'email existe déjà
        if (laboratoireRepositorie.existsByEmail(email)) {
            response.put("message", "Email déjà utilisé");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }

        try {
            // Nom de fichier unique avec horodatage
            String fileName = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + "_" + img.getOriginalFilename();

            // Créer le dossier s’il n’existe pas
            File uploadDir = new File(UPLOAD_DIRECTORY);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // Sauvegarder l’image
            Path filePath = Paths.get(UPLOAD_DIRECTORY + fileName);
            Files.write(filePath, img.getBytes());

            // Créer l'objet Laboratoire
            Laboratoire laboratoire = new Laboratoire();
            laboratoire.setNom(nom);

            laboratoire.setEmail(email);
            laboratoire.setMp(bCryptPasswordEncoder.encode(mp)); // important : encoder le mot de passe
            laboratoire.setAdress(adress);
            laboratoire.setTelephone(telephone);
            laboratoire.setImg(fileName);
            laboratoire.setActive(false);// pour l activation de compte
            Laboratoire saved = laboratoireService.ajouterLaboratoire(laboratoire);
            notificationService.createNotification(
                    "Nouvelle demande d'inscription laboratoire : " + email,
                    "Laboratoire"
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);



        } catch (IOException e) {
            response.put("message", "Erreur lors de l’enregistrement de l’image");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}

