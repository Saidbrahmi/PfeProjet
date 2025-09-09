package com.pfe.Docare.Repositorie;

import com.pfe.Docare.Entite.Admine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdmineRepositorie extends JpaRepository<Admine,Long>{
    boolean existsByEmail(String email);

    Admine findAdmineByEmail(String email);
}
