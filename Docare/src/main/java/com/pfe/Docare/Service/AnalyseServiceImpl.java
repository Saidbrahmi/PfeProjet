package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Analyse;
import com.pfe.Docare.Entite.Laboratoire;
import com.pfe.Docare.Entite.Medecin;
import com.pfe.Docare.Entite.Patient;
import com.pfe.Docare.Repositorie.AnalyseRepositorie;
import com.pfe.Docare.Repositorie.LaboratoireRepositorie;
import com.pfe.Docare.Repositorie.MedecinRepositorie;
import com.pfe.Docare.Repositorie.PatientRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AnalyseServiceImpl implements AnalyseService {
    @Autowired
    MedecinRepositorie medecinRepositorie;
    @Autowired
    LaboratoireRepositorie laboratoireRepositorie;
    @Autowired
    PatientRepositorie patientRepositorie;
    @Autowired
    AnalyseRepositorie analyseRepositorie;
    @Override
    public Analyse ajouterAnalyse(Long medecinId,Long patientId, Analyse analyse) {
        Medecin medecin= medecinRepositorie.findById(medecinId)
                .orElseThrow(()->new RuntimeException("medecin not found"));
        Patient patient= patientRepositorie.findById(patientId)
                        .orElseThrow(()->new RuntimeException("patient not found"));
        
        // Créer une nouvelle instance d'Analyse pour éviter le problème de MERGE
        Analyse nouvelleAnalyse = new Analyse();
        nouvelleAnalyse.setMedecin(medecin);
        nouvelleAnalyse.setPatient(patient);
        nouvelleAnalyse.setTestMedecin(analyse.getTestMedecin());
        // Ne pas définir l'ID - laissez Hibernate le générer automatiquement
        
        return analyseRepositorie.save(nouvelleAnalyse);
    }

    @Override
    public Analyse modifierAnalyseByLabo(Long anlayseId, Long laboratoireId, Long patientId, String testLabo) {
     Analyse analyse=analyseRepositorie.findById(anlayseId)
             .orElseThrow(()->new RuntimeException("analyse not found"));
     Laboratoire laboratoire=laboratoireRepositorie.findById(laboratoireId)
             .orElseThrow(()->new RuntimeException("Laboratoire not found"));

        Patient patient= patientRepositorie.findById(patientId)
                .orElseThrow(()->new RuntimeException("patient not found"));
        analyse.setLaboratoire(laboratoire);
        analyse.setPatient(patient);
        analyse.setTestLabo(testLabo);
        return analyseRepositorie.save(analyse);
    }

    @Override
    public List<Analyse> afficherAnalyse() {
       return analyseRepositorie.findAll();
    }

    @Override
    public List<Analyse> afficherAnalyseByMedecin(Long medecinId) {
        return analyseRepositorie.findByMedecinId(medecinId);
    }

    @Override
    public List<Analyse> afficherAnalyseByLabo(Long laboratoitoireId) {
        return analyseRepositorie.findByLaboratoireId(laboratoitoireId);
    }

    @Override
    public List<Analyse> afficherAnalyseByPatinet(Long patientId) {
        return analyseRepositorie.findByPatientId(patientId);
    }


    @Override
    public void deleteAnalyse(Long id) {
        if (!analyseRepositorie.existsById(id)) {
            throw new RuntimeException("Analyse introuvable avec l'ID : " + id);
        }
        analyseRepositorie.deleteById(id);
    }

    public Analyse choisirLaboratoire(Long analyseId, Long laboratoireId) {
        Analyse analyse = analyseRepositorie.findById(analyseId)
                .orElseThrow(() -> new RuntimeException("Analyse not found"));
        Laboratoire laboratoire = laboratoireRepositorie.findById(laboratoireId)
                .orElseThrow(() -> new RuntimeException("Laboratoire not found"));
        analyse.setLaboratoire(laboratoire);
        return analyseRepositorie.save(analyse);
    }

}
