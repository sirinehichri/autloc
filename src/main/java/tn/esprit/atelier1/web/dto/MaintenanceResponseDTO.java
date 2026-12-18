package tn.esprit.atelier1.web.dto;

import java.time.LocalDate;

public record MaintenanceResponseDTO(
        Long idMaintenance,
        LocalDate dateDebut,
        LocalDate dateFin,
        String description,
        VehiculeDTO vehicule
) {
    public record VehiculeDTO(
            Long idVehicule,
            String immatriculation,
            String marque,
            String modele
    ) {}
}