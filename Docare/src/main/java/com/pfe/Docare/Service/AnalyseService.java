package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Analyse;

import java.util.List;

public interface AnalyseService {
    Analyse ajouterAnalyse(Long medecinId,Long patientId ,Analyse analyse );
    Analyse modifierAnalyseByLabo(Long anlyseId,Long laboratoireId,Long patientId,String testLabo);

    List<Analyse> afficherAnalyse();
    List<Analyse> afficherAnalyseByMedecin(Long medecinId);
    List<Analyse> afficherAnalyseByLabo(Long laboratoitoireId);
    List<Analyse> afficherAnalyseByPatinet(Long patientId);
    
    // Nouvelle méthode pour supprimer une analyse
    void deleteAnalyse(Long id);
    Analyse choisirLaboratoire(Long analyseId, Long laboratoireId);
}
