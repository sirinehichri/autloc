
package tn.esprit.atelier1.service;

import tn.esprit.atelier1.web.dto.EquipementRequestDTO;
import tn.esprit.atelier1.web.dto.EquipementResponseDTO;

import java.util.List;

public interface IEquipementService {

    EquipementResponseDTO ajouterEquipement(EquipementRequestDTO equipementDTO);

    EquipementResponseDTO modifierEquipement(Long id, EquipementRequestDTO equipementDTO);

    EquipementResponseDTO recupererEquipement(Long id);

    List<EquipementResponseDTO> recupererTousLesEquipements();

    void supprimerEquipement(Long id);
}
