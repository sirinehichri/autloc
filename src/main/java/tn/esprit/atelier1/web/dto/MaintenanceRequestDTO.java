package tn.esprit.atelier1.web.dto;

import java.time.LocalDate;

public record MaintenanceRequestDTO(
        LocalDate dateDebut,
        LocalDate dateFin,
        String description,
        Long vehiculeId
) {}