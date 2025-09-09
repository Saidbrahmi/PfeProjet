package com.pfe.Docare.Repositorie;

import com.pfe.Docare.Entite.Pharmacie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PharmacieRepositorie extends JpaRepository<Pharmacie,Long> {
    boolean existsByEmail(String email);

    Pharmacie findPharmacieByEmail(String email);
}
