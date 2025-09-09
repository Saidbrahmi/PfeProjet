package com.pfe.Docare.Repositorie;

import com.pfe.Docare.Entite.JourOff;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface JourOffRepository extends JpaRepository<JourOff, Long> {
        List<JourOff> findByMedecinId(Long medecinId);
        boolean existsByMedecin_IdAndDateOff(Long medecinId, LocalDate dateOff);

}
