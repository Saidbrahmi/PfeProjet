package com.pfe.Docare.Repositorie;

import com.pfe.Docare.Entite.Medecin;
import com.pfe.Docare.Entite.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepositorie extends JpaRepository<Patient,Long> {
    Patient findPatientByEmail(String email);
}
