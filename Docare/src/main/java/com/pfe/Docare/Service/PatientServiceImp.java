package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Patient;
import com.pfe.Docare.Repositorie.PatientRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Service

public class PatientServiceImp implements PatientService{
    @Autowired
    PatientRepositorie patientRepositorie;


    @Override
    public Patient ajouterPatient(Patient patient) {
        return patientRepositorie.save(patient);
    }




    @Override
    public Patient modifierPatient(Patient patientModifie, Long id) {
        Patient existingPatient = patientRepositorie.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient non trouvé avec l'id : " + id));

        existingPatient.setNom(patientModifie.getNom());
        existingPatient.setPrenom(patientModifie.getPrenom());
        existingPatient.setEmail(patientModifie.getEmail());
        existingPatient.setMp(patientModifie.getMp());
        existingPatient.setTelephone(patientModifie.getTelephone());

        return patientRepositorie.save(existingPatient);
    }

    @Override
    public void supprimerPatient(Long id) {
        patientRepositorie.deleteById(id);


    }

    @Override
    public Optional<Patient> afficherPatientById(Long id) {
        return patientRepositorie.findById(id);
    }

    @Override
    public List<Patient> afficherPatient() {
        return patientRepositorie.findAll();
    }


}
