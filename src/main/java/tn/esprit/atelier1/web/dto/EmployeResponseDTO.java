
package tn.esprit.atelier1.web.dto;

import tn.esprit.atelier1.domain.RoleEmploye;

public record EmployeResponseDTO(
        Long idEmploye,
        String nom,
        String prenom,
        RoleEmploye role,
        AgenceDTO agence
) {
    public record AgenceDTO(
            Long idAgence,
            String nom,
            String ville
    ) {}
}
