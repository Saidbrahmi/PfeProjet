package com.pfe.Docare.Dto;

import java.time.LocalDateTime;

public class RendezVousRequestDTO {
    public LocalDateTime dateHeure;
    public String modeConsultation; // ex: "PRESENTIEL" ou "EN_LIGNE"
    public Long patientId;
    public Long medecinId;
}