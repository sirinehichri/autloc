package tn.esprit.atelier1.web.dto;

import tn.esprit.atelier1.domain.CategorieVehicule;
import tn.esprit.atelier1.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.Set;

public record VehiculeResponseDTO(
        Long idVehicule,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        AgenceDTO agence,
        Set<EquipementDTO> equipements
) {
    public record AgenceDTO(
            Long idAgence,
            String nom,
            String ville
    ) {}

    public record EquipementDTO(
            Long idEquipement,
            String libelle
    ) {}
}