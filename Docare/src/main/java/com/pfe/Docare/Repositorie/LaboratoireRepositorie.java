package com.pfe.Docare.Repositorie;

import com.pfe.Docare.Entite.Laboratoire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaboratoireRepositorie extends JpaRepository<Laboratoire,Long> {

    boolean existsByEmail(String email);

    Laboratoire findByEmail(String email);
}
