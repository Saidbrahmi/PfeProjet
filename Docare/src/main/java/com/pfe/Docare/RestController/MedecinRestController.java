package com.pfe.Docare.RestController;
import com.pfe.Docare.Entite.Admine;


import com.pfe.Docare.Entite.Laboratoire;
import com.pfe.Docare.Entite.Medecin;
import com.pfe.Docare.Repositorie.MedecinRepositorie;
import com.pfe.Docare.Service.EmailService;
import com.pfe.Docare.Service.MedecinService;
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
@RequestMapping(value = "/medecin")
@CrossOrigin("*")

public class MedecinRestController {

    @Autowired
    MedecinService medecinService;
    @Autowired
    NotificationService notificationService;
    private static final String UPLOAD_DIRECTORY = System.getProperty("user.dir") + "/uploads/";
    private BCryptPasswordEncoder bCryptPasswordEncoder =new BCryptPasswordEncoder();
    @Autowired
    MedecinRepositorie medecinRepositorie;
    @Autowired
    EmailService  emailFService;



    @PostMapping
    public ResponseEntity<?> ajouterMedecin(
            @RequestParam("nom") String nom,
            @RequestParam("prenom") String prenom,
            @RequestParam("email") String email,
            @RequestParam("mp") String mp,
            @RequestParam("specialite") String specialite,
            @RequestParam("telephone") Long telephone,
            @RequestParam("adress") String adress,

            @RequestParam("img") MultipartFile img
    ) throws IOException {
        Map<String, Object> response = new HashMap<>();

        if (medecinRepositorie.existsByEmail(email))
              {
               response.put("give me message","email existe deja");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }

        String fileName = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + "_" + img.getOriginalFilename();
        File uploadDir = new File(UPLOAD_DIRECTORY);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        Path filePath = Paths.get(UPLOAD_DIRECTORY + fileName);
        Files.write(filePath, img.getBytes());

        Medecin medecin = new Medecin();
        medecin.setNom(nom);
        medecin.setPrenom(prenom);
        medecin.setEmail(email);
        medecin.setMp(bCryptPasswordEncoder.encode(mp));
        medecin.setSpecialite(specialite);
        medecin.setTelephone(telephone);
        medecin.setAdress(adress);

        medecin.setImg(fileName);

        Medecin saved = medecinService.ajouterMedecin(medecin);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }



    @RequestMapping(method = RequestMethod.GET)
    public List<Medecin> affichermedecin(){
        return medecinService.afficherMedecin();
    }
    @RequestMapping(method = RequestMethod.DELETE,value = "/{id}")
    public void supprimerMedecin(@PathVariable("id") Long id) {
        medecinService.supprimerMedecin(id);
    }

    @RequestMapping(method = RequestMethod.GET,value = "/{id}")
    public Optional<Medecin> afficherMedecinById(@PathVariable("id") Long id)
    {
        return medecinService.afficherMedecinById(id);
    }

  /*  @PutMapping(value = "/{id}")
    public ResponseEntity<?> modifierMedecin(
            @PathVariable("id") Long id,
            @RequestParam(value = "nom", required = false) String nom,
            @RequestParam(value = "prenom", required = false) String prenom,
            @RequestParam(value = "email", required = false) String email,
            @RequestParam(value = "mp", required = false) String mp,
            @RequestParam(value = "specialite", required = false) String specialite,
            @RequestParam(value = "telephone", required = false) Long telephone,
            @RequestParam(value = "adress", required = false) String adress,
            @RequestParam(value = "img", required = false) MultipartFile img
    ) throws IOException {
        Optional<Medecin> optionalMedecin = medecinRepositorie.findById(id);
        if (!optionalMedecin.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Médecin non trouvé");
        }
        Medecin medecin = optionalMedecin.get();

        if (nom != null) medecin.setNom(nom);
        if (prenom != null) medecin.setPrenom(prenom);
        if (email != null) medecin.setEmail(email);
        if (mp != null && !mp.isEmpty()) medecin.setMp(bCryptPasswordEncoder.encode(mp));
        if (specialite != null) medecin.setSpecialite(specialite);
        if (telephone != null) medecin.setTelephone(telephone);
        if (adress != null) medecin.setAdress(adress);

        if (img != null && !img.isEmpty()) {
            String fileName = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + "_" + img.getOriginalFilename();
            File uploadDir = new File(UPLOAD_DIRECTORY);
            if (!uploadDir.exists()) uploadDir.mkdirs();
            Path filePath = Paths.get(UPLOAD_DIRECTORY + fileName);
            Files.write(filePath, img.getBytes());
            medecin.setImg(fileName);
        }

        Medecin saved = medecinRepositorie.save(medecin);
        return ResponseEntity.ok(saved);
    }*/



    @PostMapping("/login")
    public ResponseEntity<Map<String,Object>>LoginMedecin(@RequestBody Medecin medecin){
        HashMap<String,Object> Reponce=new HashMap<>();
        Medecin userForm =medecinRepositorie.findMedecinByEmail(medecin.getEmail());
        if (userForm==null){
            Reponce.put("give me message","remplire votre champs");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Reponce);

        }
        else {
            boolean compare = this.bCryptPasswordEncoder.matches(medecin.getMp(), userForm.getMp());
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
    @RequestMapping(value = "/{id}" ,method = RequestMethod.PUT)
    public Medecin modifierMedecin (@PathVariable("id") Long id, @RequestBody Medecin medecin){
        Medecin newMedecin = null;
        if (medecinRepositorie.findById(id).isPresent()) { //ken user deja mawjoud
            Medecin medecin1 = medecinRepositorie.findById(id).get();
            var fouid = medecin.getId();
            var nom = medecin.getNom();
            var prenom = medecin.getPrenom();
            var email = medecin.getEmail();
            var mp = medecin.getMp();
            var tlf = medecin.getTelephone();
            var adresse = medecin.getAdress();


            medecin1.setId(fouid);
            medecin1.setNom(nom);
            medecin1.setPrenom(prenom);
            medecin1.setEmail(email);
            medecin1.setMp(mp);
            medecin1.setTelephone(tlf);
            medecin1.setAdress(adresse);




//mta3 yjih mail fih l etat
            medecin.setMp(this.bCryptPasswordEncoder.encode(medecin1.getMp()));
            if (medecin.isActive() != medecin1.isActive()) {
                //ternary expression
                String etat = medecin1.isActive() ? "Bloqué" : "Accepté";
                emailFService.sendEmail(medecin1.getEmail(), "L'etat de votre compte", "votre compte a été " + etat);
            }
            medecin1.setActive(medecin.isActive());
            newMedecin = medecinRepositorie.save(medecin1);
        }
        return newMedecin;
    }




    @PostMapping("/register")
    public ResponseEntity<?> registerMedecin(
            @RequestParam("nom") String nom,
            @RequestParam("prenom") String prenom,
            @RequestParam("email") String email,
            @RequestParam("mp") String mp,
            @RequestParam("specialite") String specialite,
            @RequestParam("telephone") Long telephone,
            @RequestParam("adress") String adress,
            @RequestParam("img") MultipartFile img
    ) throws IOException {
        Map<String, Object> response = new HashMap<>();

        if (mp == null || mp.isEmpty()) {
            response.put("message", "Mot de passe obligatoire");
            return ResponseEntity.badRequest().body(response);
        }

        if (medecinRepositorie.existsByEmail(email)) {
            response.put("message", "Email déjà utilisé !");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }

        // Sauvegarde fichier image
        String fileName = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + "_" + img.getOriginalFilename();
        File uploadDir = new File(UPLOAD_DIRECTORY);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        Path filePath = Paths.get(UPLOAD_DIRECTORY + fileName);
        Files.write(filePath, img.getBytes());

        Medecin medecin = new Medecin();
        medecin.setNom(nom);
        medecin.setPrenom(prenom);
        medecin.setEmail(email);
        medecin.setMp(bCryptPasswordEncoder.encode(mp));
        medecin.setSpecialite(specialite);
        medecin.setTelephone(telephone);
        medecin.setAdress(adress);
        medecin.setImg(fileName);

        medecin.setActive(false); // Compte désactivé par défaut

        Medecin savedMedecin = medecinRepositorie.save(medecin);

        notificationService.createNotification(
                "Nouvelle demande d'inscription Médecin : " + medecin.getEmail(),
                "MEDECIN"
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(savedMedecin);
    }

}
