package com.pfe.Docare.Repositorie;

import com.pfe.Docare.Entite.Medecin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedecinRepositorie extends JpaRepository<Medecin,Long> {
    boolean existsByEmail(String email);

    Medecin findMedecinByEmail(String email);
}
