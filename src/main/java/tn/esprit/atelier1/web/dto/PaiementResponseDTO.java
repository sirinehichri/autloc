package tn.esprit.atelier1.web.dto;

import tn.esprit.atelier1.domain.ModePaiement;
import java.math.BigDecimal;
import java.time.LocalDate;

public record PaiementResponseDTO(
        Long idPaiement,
        BigDecimal montant,
        LocalDate datePaiement,
        ModePaiement modePaiement,
        ContratDTO contrat
) {
    public record ContratDTO(
            Long idContrat
    ) {}
}