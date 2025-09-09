package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Admine;

import java.lang.reflect.Modifier;
import java.util.List;
import java.util.Optional;

public interface AdmineService {
    Admine ajouterAdmine(Admine admine);
    Admine modifierAdmine(Admine admine,Long id);
    void suprimerAdmine(Long id);
    Optional<Admine>afficherAdmineById(Long id);
    List<Admine> afficherAdmine();
}
