package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Medecin;

import java.util.List;
import java.util.Optional;

public interface MedecinService {

    Medecin ajouterMedecin(Medecin medecin);
    Medecin modifierMedecin(Medecin medecin,Long id);
    void supprimerMedecin(Long id);
    Optional<Medecin> afficherMedecinById(Long id);
    List<Medecin> afficherMedecin();
    Medecin registerMedecin(Medecin medecin);

}
