package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Medecin;
import com.pfe.Docare.Repositorie.MedecinRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service

public class MedecinServiceImp implements MedecinService{
    @Autowired
    MedecinRepositorie medecinRepositorie;


    @Override
    public Medecin ajouterMedecin(Medecin medecin) {
        return medecinRepositorie.save(medecin);
    }

    @Override
    public Medecin modifierMedecin(Medecin medecin, Long id) {
        return medecinRepositorie.save(medecin);
    }

    @Override
    public void supprimerMedecin(Long id) {
        medecinRepositorie.deleteById(id);

    }

    @Override
    public Optional<Medecin> afficherMedecinById(Long id) {
        return medecinRepositorie.findById(id);
    }

    @Override
    public List<Medecin> afficherMedecin() {
        return medecinRepositorie.findAll();
    }

    @Override
    public Medecin registerMedecin(Medecin medecin) {
        return medecinRepositorie.save(medecin);
    }


}
