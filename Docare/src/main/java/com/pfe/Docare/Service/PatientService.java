package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Patient;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PatientService {

    Patient  ajouterPatient(Patient patient);
    Patient modifierPatient(Patient patient,Long id);
    void supprimerPatient(Long id);
    Optional<Patient>afficherPatientById(Long ID);

    List<Patient>afficherPatient();




}
