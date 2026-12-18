
package tn.esprit.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.atelier1.domain.Equipement;
import tn.esprit.atelier1.repository.IEquipementRepository;
import tn.esprit.atelier1.web.dto.EquipementRequestDTO;
import tn.esprit.atelier1.web.dto.EquipementResponseDTO;
import tn.esprit.atelier1.web.mapper.EquipementMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementServiceImpl implements IEquipementService {

    private final IEquipementRepository equipementRepository;
    private final EquipementMapper equipementMapper;

    @Override
    public EquipementResponseDTO ajouterEquipement(EquipementRequestDTO equipementDTO) {
        Equipement equipement = equipementMapper.toEntity(equipementDTO);
        Equipement savedEquipement = equipementRepository.save(equipement);

        return equipementMapper.toResponseDTO(savedEquipement);
    }

    @Override
    public EquipementResponseDTO modifierEquipement(
            Long id, EquipementRequestDTO equipementDTO) {

        Equipement equipement = equipementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Equipement introuvable : " + id));

        equipement.setLibelle(equipementDTO.libelle());

        Equipement updatedEquipement = equipementRepository.save(equipement);

        return equipementMapper.toResponseDTO(updatedEquipement);
    }

    @Override
    public EquipementResponseDTO recupererEquipement(Long id) {
        Equipement equipement = equipementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Equipement introuvable : " + id));

        return equipementMapper.toResponseDTO(equipement);
    }

    @Override
    public List<EquipementResponseDTO> recupererTousLesEquipements() {
        return equipementRepository.findAll()
                .stream()
                .map(equipementMapper::toResponseDTO)
                .toList();
    }

    @Override
    public void supprimerEquipement(Long id) {
        if (!equipementRepository.existsById(id)) {
            throw new RuntimeException("Equipement introuvable : " + id);
        }

        equipementRepository.deleteById(id);
    }
}
