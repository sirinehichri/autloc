package tn.esprit.atelier1.web.dto;

import tn.esprit.atelier1.domain.ModePaiement;
import java.math.BigDecimal;
import java.time.LocalDate;

public record PaiementRequestDTO(
        BigDecimal montant,
        LocalDate datePaiement,
        ModePaiement modePaiement,
        Long contratId
) {}