
package tn.esprit.atelier1.web.dto;

import tn.esprit.atelier1.domain.RoleEmploye;

public record EmployeRequestDTO(
        String nom,
        String prenom,
        RoleEmploye role,
        Long agenceId
) {}
