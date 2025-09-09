package com.pfe.Docare.RestController;

import com.pfe.Docare.Entite.Admine;
import com.pfe.Docare.Entite.Patient;
import com.pfe.Docare.Entite.Pharmacie;
import com.pfe.Docare.Repositorie.PharmacieRepositorie;
import com.pfe.Docare.Service.NotificationService;
import com.pfe.Docare.Service.PharmacieService;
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
@RequestMapping(value = "/pharmacie")
@CrossOrigin("*")


public class PharmacieRestController {
    @Autowired
    PharmacieService pharmacieService;
    @Autowired
    PharmacieRepositorie pharmacieRepositorie;

    @Autowired
    NotificationService notificationService;
    private static final String UPLOAD_DIRECTORY = System.getProperty("user.dir") + "/uploads/";

    private BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<?> ajouterPharmacie(
            @RequestParam("nom") String nom,
            @RequestParam("prenom") String prenom,
            @RequestParam("email") String email,
            @RequestParam("mp") String mp,
            @RequestParam("adress") String adress,
            @RequestParam("telephone") Long telephone,
            @RequestParam("img") MultipartFile img

    ) throws IOException {
        HashMap<String, Object> reponse = new HashMap<>();

        // Vérifier si l'email existe déjà
        if (pharmacieRepositorie.existsByEmail(email)) {
            reponse.put("message", "Email existe déjà");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(reponse);
        }

        Pharmacie pharmacie = new Pharmacie();
        pharmacie.setNom(nom);
        pharmacie.setPrenom(prenom);
        pharmacie.setEmail(email);
        pharmacie.setMp(mp);
        pharmacie.setAdress(adress);
        pharmacie.setTelephone(telephone);
        String currentDate = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String fileName = currentDate + "_" + img.getOriginalFilename();
        pharmacie.setImg(fileName);
        File directory = new File(UPLOAD_DIRECTORY);
        if (!directory.exists()) {
            directory.mkdirs();
        }
        byte[] bytes = img.getBytes();
        Path path = Paths.get(UPLOAD_DIRECTORY + fileName);
        Files.write(path, bytes);
        Pharmacie saved = pharmacieService.ajouterPharmacie(pharmacie);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);

    }

    @RequestMapping(method = RequestMethod.PUT, value = "/{id}")
    public Pharmacie modifierPharmacie(
            @PathVariable("id") Long id,
            @RequestParam("nom") String nom,
            @RequestParam("prenom") String prenom,
            @RequestParam("email") String email,
            @RequestParam("mp") String mp,
            @RequestParam("adress") String adress,
            @RequestParam("telephone") Long telephone,
            @RequestParam(value = "img", required = false) MultipartFile img
    ) throws IOException {

        Optional<Pharmacie> optionalPharmacie = pharmacieService.findPharmacieById(id);

        if (optionalPharmacie.isEmpty()) {

            throw new RuntimeException("Pharmacie non trouvée avec id = " + id);

        }

        Pharmacie pharmacie = optionalPharmacie.get();

        pharmacie.setNom(nom);
        pharmacie.setPrenom(prenom);
        pharmacie.setEmail(email);
        pharmacie.setMp(mp);
        pharmacie.setAdress(adress);
        pharmacie.setTelephone(telephone);

        if (img != null && !img.isEmpty()) {
            String currentDate = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
            String fileName = currentDate + "_" + img.getOriginalFilename();

            // Créer le dossier uploads s'il n'existe pas
            File directory = new File(UPLOAD_DIRECTORY);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            byte[] bytes = img.getBytes();
            Path path = Paths.get(UPLOAD_DIRECTORY + fileName);
            Files.write(path, bytes);

            pharmacie.setImg(fileName);
        }

        return pharmacieService.ajouterPharmacie(pharmacie);
    }

    @RequestMapping(method = RequestMethod.GET)
    public List<Pharmacie> afficherpharmacie(Pharmacie pharmacie){
        return pharmacieService.afficherPharmacie();
    }

    @RequestMapping(method = RequestMethod.GET,value = "/{id}")
    public Optional<Pharmacie>afficherPharmacieById(@PathVariable("id") Long id)
    {
        return pharmacieService.afficherPharmacieById(id);
    }

    @RequestMapping(method = RequestMethod.DELETE,value = "/{id}")
    public void supprimerPharmacie(@PathVariable("id") Long id) {
        pharmacieService.suprimerPharmacie(id);
    }


    @PostMapping("/login")
    public ResponseEntity<Map<String,Object>>LoginPharmacie(@RequestBody Pharmacie pharmacie){
        HashMap<String,Object> Reponce=new HashMap<>();
        Pharmacie userForm =pharmacieRepositorie.findPharmacieByEmail(pharmacie.getEmail());
        if (userForm==null){
            Reponce.put("give me message","remplire votre champs");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Reponce);

        }
        else {
            boolean compare = this.bCryptPasswordEncoder.matches(pharmacie.getMp(), userForm.getMp());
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
    public ResponseEntity<?> registerPharmacie(
            @RequestParam("nom") String nom,
            @RequestParam("prenom") String prenom,
            @RequestParam("email") String email,
            @RequestParam("mp") String mp,
            @RequestParam("adress") String adress,
            @RequestParam("telephone") Long telephone,
            @RequestParam("img") MultipartFile img
    ) {
        Map<String, Object> response = new HashMap<>();

        // Vérifier si l'email existe déjà
        if (pharmacieRepositorie.existsByEmail(email)) {
            response.put("message", "Email déjà utilisé");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }

        try {
            // Nom de fichier unique avec horodatage
            String fileName = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + "_" + img.getOriginalFilename();

            // Créer le dossier s'il n'existe pas
            File uploadDir = new File(UPLOAD_DIRECTORY);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // Sauvegarder l'image sur le disque
            Path filePath = Paths.get(UPLOAD_DIRECTORY + fileName);
            Files.write(filePath, img.getBytes());

            // Créer et enregistrer la pharmacie
            Pharmacie pharmacie = new Pharmacie();
            pharmacie.setNom(nom);
            pharmacie.setPrenom(prenom);
            pharmacie.setEmail(email);
            pharmacie.setMp(mp);
            pharmacie.setAdress(adress);
            pharmacie.setTelephone(telephone);
            pharmacie.setImg(fileName);
            pharmacie.setActive(false);// pour l activation de compte
            Pharmacie savedPharmacie = pharmacieService.ajouterPharmacie(pharmacie);
            notificationService.createNotification(
                    "Nouvelle demande d'inscription pharmacie : " + email,
                    "PHARMACIE"
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(savedPharmacie);

        } catch (IOException e) {
            response.put("message", "Erreur lors de l’enregistrement de l’image");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }



}
