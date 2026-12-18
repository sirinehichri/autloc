
package tn.esprit.atelier1.service;

import tn.esprit.atelier1.web.dto.AgenceRequestDTO;
import tn.esprit.atelier1.web.dto.AgenceResponseDTO;

import java.util.List;

public interface IAgenceService {

    AgenceResponseDTO ajouterAgence(AgenceRequestDTO agenceDTO);

    AgenceResponseDTO modifierAgence(Long id, AgenceRequestDTO agenceDTO);

    AgenceResponseDTO recupererAgence(Long id);

    List<AgenceResponseDTO> recupererToutesLesAgences();

    void supprimerAgence(Long id);
}
