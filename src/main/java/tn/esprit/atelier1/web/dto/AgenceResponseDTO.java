
package tn.esprit.atelier1.web.dto;

public record AgenceResponseDTO(
        Long idAgence,
        String nom,
        String ville,
        String adresse,
        String telephone
) {}
