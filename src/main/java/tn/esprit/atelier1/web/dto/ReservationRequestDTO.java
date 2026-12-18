package tn.esprit.atelier1.web.dto;

import tn.esprit.atelier1.domain.StatutReservation;
import java.time.LocalDate;

public record ReservationRequestDTO(
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        Long vehiculeId,
        Long clientId,
        Long contratId
) {}