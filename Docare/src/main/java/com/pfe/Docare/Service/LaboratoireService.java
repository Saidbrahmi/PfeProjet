package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Laboratoire;

import java.util.List;
import java.util.Optional;

public interface LaboratoireService {
    Laboratoire ajouterLaboratoire(Laboratoire laboratoire);
    Laboratoire modifierLaboratoire(Laboratoire laboratoire,Long id);
    void supprimerLaboratoire(Long id);

    List<Laboratoire> afficherLaboratoire();


    Optional<Laboratoire> findLaboratoireById(Long id);
}
