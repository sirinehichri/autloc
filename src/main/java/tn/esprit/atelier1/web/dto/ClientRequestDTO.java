
package tn.esprit.atelier1.web.dto;

import java.time.LocalDate;

public record ClientRequestDTO(
        String nom,
        String prenom,
        String email,
        String telephone,
        String numPermis,
        LocalDate dateInscription
) {}
