package com.pfe.Docare.Service;

import com.pfe.Docare.Dto.CreneauDTO;
import com.pfe.Docare.Entite.*;
import com.pfe.Docare.Exception.ResourceConflictException;
import com.pfe.Docare.Repositorie.JourOffRepository;
import com.pfe.Docare.Repositorie.MedecinRepositorie;
import com.pfe.Docare.Repositorie.PatientRepositorie;
import com.pfe.Docare.Repositorie.RendezvousRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RendezvousServiceImp implements RendezvousService {

    @Autowired
    private RendezvousRepositorie rendezvousRepository;
    @Autowired
    private PatientRepositorie patientRepository;
    @Autowired
    private MedecinRepositorie medecinRepository;
    @Autowired
    private JourOffRepository jourOffRepository;

    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(RendezvousServiceImp.class);

    @Override
    public Rendezvous creerRendezVous(Long medecinId, Long patientId, String modeConsultationStr, LocalDateTime dateHeure) {
        try {
            // Vérifier si le créneau est déjà réservé
            if (rendezvousRepository.existsByMedecinIdAndDateHeure(medecinId, dateHeure)) {
                throw new ResourceConflictException("Créneau déjà réservé");
            }

            // Récupérer le patient et le médecin
            Patient patient = patientRepository.findById(patientId)
                    .orElseThrow(() -> new RuntimeException("Patient non trouvé"));
            Medecin medecin = medecinRepository.findById(medecinId)
                    .orElseThrow(() -> new RuntimeException("Médecin non trouvé"));

            // Créer le rendez-vous
            Rendezvous rdv = new Rendezvous();
            rdv.setDateHeure(dateHeure);
            rdv.setPatient(patient);
            rdv.setMedecin(medecin);

            // Définir le mode de consultation
            ModeConsultation modeConsultation = ModeConsultation.valueOf(modeConsultationStr.toUpperCase());
            rdv.setModeConsultation(modeConsultation);
            rdv.setEnLigne(modeConsultation == ModeConsultation.EN_LIGNE);

            // Définir le statut et le paiement en fonction du mode
            if (modeConsultation == ModeConsultation.EN_LIGNE) {
                rdv.setPaiementEffectue(false);
                rdv.setStatutRendezVous(StatutRendezVous.RES); // RESERVE pour consultation en ligne
                rdv.setEstReserve(true);

                // Générer un lien de visio unique
                String token = UUID.randomUUID().toString();
                rdv.setLienVisio("https://visio.example.com/" + medecinId + "/" + token);
            } else {
                rdv.setPaiementEffectue(true);
                rdv.setStatutRendezVous(StatutRendezVous.RES); // RESERVE pour consultation présentielle
                rdv.setEstReserve(true);
                rdv.setLienVisio(null); // pas de visio pour présentiel
            }

            // Sauvegarder le rendez-vous en base
            return rendezvousRepository.save(rdv);
        } catch (Exception e) {
            logger.error("Erreur lors de la création du rendez-vous: {}", e.getMessage());
            throw new RuntimeException("Erreur lors de la création du rendez-vous: " + e.getMessage());
        }
    }

    @Override
    public Rendezvous payerRendezVous(Long id) {
        try {
            Rendezvous rv = rendezvousRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Rendez-vous non trouvé"));

            // Utiliser CONFIRME au lieu de RESERVE pour un paiement réussi
            rv.setStatutRendezVous(StatutRendezVous.CON);
            rv.setPaiementEffectue(true);

            if ("EN_LIGNE".equals(rv.getModeConsultation())) {
                // générer un lien unique pour la consultation en ligne
                rv.setLienConsultation("https://meet.example.com/consultation/" + rv.getId());
            }

            return rendezvousRepository.save(rv);
        } catch (Exception e) {
            logger.error("Erreur lors du paiement du rendez-vous {}: {}", id, e.getMessage());
            throw new RuntimeException("Erreur lors du traitement du paiement: " + e.getMessage());
        }
    }

    @Override
    public List<CreneauDTO> genererCreneauxPourMedecin(Long medecinId, LocalDate date) {
        logger.info("Génération des créneaux pour médecin {} à {}", medecinId, date);

        // Pas de créneaux le weekend
        if (date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY)
            return new ArrayList<>();

        // Pas de créneaux si jour off
        if (jourOffRepository.existsByMedecin_IdAndDateOff(medecinId, date))
            return new ArrayList<>();

        Medecin medecin = medecinRepository.findById(medecinId)
                .orElseThrow(() -> new RuntimeException("Médecin non trouvé"));

        List<CreneauDTO> creneaux = new ArrayList<>();
        creneaux.addAll(genererCreneauxParPeriode(medecin, date, LocalTime.of(8, 0), LocalTime.of(12, 0)));
        creneaux.addAll(genererCreneauxParPeriode(medecin, date, LocalTime.of(14, 0), LocalTime.of(18, 0)));

        // Récupérer les rendez-vous existants pour ce médecin et cette date
        List<Rendezvous> rdvsExistants = rendezvousRepository.findByMedecinIdAndDateHeureBetween(
                medecinId,
                date.atStartOfDay(),
                date.atTime(23, 59)
        );

        // Filtrer les créneaux : supprimer ceux qui sont bloqués (statut BLOQUE)
        List<CreneauDTO> filtered = creneaux.stream()
                .filter(cr -> rdvsExistants.stream().noneMatch(rdv ->
                        rdv.getDateHeure().equals(cr.getDateHeure())
                                && rdv.getStatutRendezVous() == StatutRendezVous.BLOQUER // <--- adapter ce nom si nécessaire
                ))
                .collect(Collectors.toList());

        return filtered;
    }

    @Override
    public List<Rendezvous> listerCreneauxDisponibles(Long medecinId, LocalDate date) {
        // Si cette méthode ne sert pas, soit tu la supprimes, soit tu délègues à listerCreneauxDisponiblesDTO
        return rendezvousRepository.findByMedecinIdAndDateHeureBetween(
                medecinId,
                date.atStartOfDay(),
                date.atTime(23, 59)
        );
    }

    @Override
    public List<CreneauDTO> listerCreneauxDisponiblesDTO(Long medecinId, LocalDate date) {
        // Génère tous les créneaux possibles
        List<CreneauDTO> creneaux = genererCreneauxPourMedecin(medecinId, date);

        // Charge les RDV réservés de ce médecin sur cette date
        List<Rendezvous> rdvs = rendezvousRepository.findByMedecinIdAndDateHeureBetween(
                medecinId,
                date.atStartOfDay(),
                date.atTime(23, 59)
        );

        // Marque les créneaux déjà réservés et ajoute les informations du patient
        for (CreneauDTO c : creneaux) {
            Rendezvous rdvReserve = rdvs.stream()
                    .filter(r -> r.getDateHeure().equals(c.getDateHeure()))
                    .findFirst()
                    .orElse(null);

            if (rdvReserve != null) {
                c.setId(rdvReserve.getId());
                c.setReserve(true);
                c.setStatutRendezVous(rdvReserve.getStatutRendezVous());
                c.setPatientId(rdvReserve.getPatient().getId());
                c.setNomPatient(rdvReserve.getPatient().getNom());
                c.setPrenomPatient(rdvReserve.getPatient().getPrenom());
            }


        }
        return creneaux;
    }

    @Override
    public List<Rendezvous> afficherRendezvousByMedecinId(Long medecinId) {
        return rendezvousRepository.findByMedecinId(medecinId);
    }

    private List<CreneauDTO> genererCreneauxParPeriode(Medecin medecin, LocalDate date, LocalTime debut, LocalTime fin) {
        List<CreneauDTO> creneaux = new ArrayList<>();
        LocalTime heureCourante = debut;

        while (heureCourante.isBefore(fin)) {
            LocalDateTime dateHeure = LocalDateTime.of(date, heureCourante);
            boolean reserve = false; // par défaut libre
            StatutRendezVous statut = reserve ? StatutRendezVous.CON : StatutRendezVous.LIB;

            creneaux.add(new CreneauDTO(dateHeure, reserve, statut));
            heureCourante = heureCourante.plusMinutes(30);
        }
        return creneaux;
    }

    @Override
    public void annulerRendezVous(Long rendezvousId) {
        Rendezvous rdv = rendezvousRepository.findById(rendezvousId)
                .orElseThrow(() -> new RuntimeException("Rendez-vous non trouvé"));
        rdv.setStatutRendezVous(StatutRendezVous.ANN);
        rendezvousRepository.save(rdv);
    }

    @Override
    public List<Rendezvous> listerRendezVousParMedecin(Long medecinId, LocalDate date) {
        return rendezvousRepository.findByMedecinIdAndDateHeureBetween(
                medecinId,
                date.atStartOfDay(),
                date.atTime(23, 59)
        );
    }

    @Override
    public List<Rendezvous> listerRendezVousParPatient(Long patientId) {
        return rendezvousRepository.findByPatientId(patientId);
    }


    @Override
    public List<Rendezvous> getRendezVousByMedecinAndStatut(Long medecinId, String status) {
        if ("TOUS".equalsIgnoreCase(status)) {
            return rendezvousRepository.findByMedecinId(medecinId);
        }
        return rendezvousRepository.findByMedecinIdAndStatut(medecinId, status);
    }

    @Override
    public void bloquerJournee(Long medecinId, LocalDate date) {
        Medecin medecin = medecinRepository.findById(medecinId)
                .orElseThrow(() -> new RuntimeException("Médecin non trouvé"));

        // Vérifier si déjà bloqué
        if (jourOffRepository.existsByMedecin_IdAndDateOff(medecinId, date)) {
            throw new ResourceConflictException("Cette journée est déjà bloquée.");
        }

        JourOff jourOff = new JourOff();

        jourOff.setMedecin(medecin);
        jourOff.setDateOff(date);

        jourOffRepository.save(jourOff);
    }

    @Override
    public void bloquerCreneauParDate(Long medecinId, LocalDateTime dateHeure) {
        // Récupérer l'objet Medecin
        Medecin medecin = medecinRepository.findById(medecinId)
                .orElseThrow(() -> new RuntimeException("Médecin non trouvé"));

        // Chercher si un rendez-vous existe déjà à cette date pour ce médecin
        Rendezvous rdv =rendezvousRepository
                .findByMedecinAndDateHeure(medecin, dateHeure)
                .orElse(null);

        if (rdv == null) {
            // Créer un nouveau rendez-vous bloqué
            rdv = new Rendezvous();
            rdv.setMedecin(medecin); // ⚠️ Utiliser l'objet Medecin
            rdv.setDateHeure(dateHeure);
        }

        rdv.setStatutRendezVous(StatutRendezVous.BLOQUER);
        rendezvousRepository.save(rdv);
    }
}
