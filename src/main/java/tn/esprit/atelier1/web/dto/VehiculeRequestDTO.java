package tn.esprit.atelier1.web.dto;

import tn.esprit.atelier1.domain.CategorieVehicule;
import tn.esprit.atelier1.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.Set;

public record VehiculeRequestDTO(
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        Long agenceId,
        Set<Long> equipementIds
) {}