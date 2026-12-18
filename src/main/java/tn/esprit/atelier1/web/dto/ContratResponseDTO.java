package tn.esprit.atelier1.web.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ContratResponseDTO(
        Long idContrat,
        LocalDate dateSignature,
        BigDecimal montantTotal,
        boolean valide,
        ReservationDTO reservation
) {
    public record ReservationDTO(Long idReservation) {}
}