package com.pfe.Docare.Repositorie;

import com.pfe.Docare.Entite.Analyse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnalyseRepositorie extends JpaRepository <Analyse,Long>{

    List<Analyse> findByMedecinId(Long medecinId);

    List<Analyse> findByLaboratoireId(Long laboratoireId);

    List<Analyse> findByPatientId(Long patientId);

}
