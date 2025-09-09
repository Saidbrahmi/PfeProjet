package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Admine;
import com.pfe.Docare.Repositorie.AdmineRepositorie;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service

public class AdmineServiceImpl implements AdmineService{
    @Autowired
    AdmineRepositorie admineRepositorie;
    @Override
    public Admine ajouterAdmine(Admine admine) {
        return admineRepositorie.save(admine);
    }

    @Override
   // public Admine modifierAdmine(Admine admine, Long id) {
     //   return admineRepositorie.save(admine);
   // }

    public Admine modifierAdmine(Admine admineModifie, Long id) {
        Admine existingAdmine = admineRepositorie.findById(id)
                .orElseThrow(() -> new RuntimeException("Admine non trouvé avec l'id : " + id));

        existingAdmine.setNom(admineModifie.getNom());
        existingAdmine.setPrenom(admineModifie.getPrenom());
        existingAdmine.setEmail(admineModifie.getEmail());
        existingAdmine.setMp(admineModifie.getMp());
        existingAdmine.setRole(admineModifie.getRole());

        return admineRepositorie.save(existingAdmine);
    }



    @Override
    public void suprimerAdmine(Long id) {
        admineRepositorie.deleteById(id);

    }

    @Override
    public Optional<Admine> afficherAdmineById(Long id) {
        return admineRepositorie.findById(id);
    }

    @Override
    public List<Admine> afficherAdmine() {
        return admineRepositorie.findAll();
    }
}
