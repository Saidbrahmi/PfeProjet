package com.pfe.Docare.Service;


import com.pfe.Docare.Entite.Pharmacie;

import java.util.List;
import java.util.Optional;

public interface PharmacieService {

    Pharmacie ajouterPharmacie(Pharmacie pharmacie);
    Pharmacie modifierPharmacie(Pharmacie pharmacie,Long id);
    void suprimerPharmacie(Long id);
    Optional<Pharmacie> afficherPharmacieById(Long id);
    List<Pharmacie> afficherPharmacie();


    Optional<Pharmacie> findPharmacieById(Long id);
}
