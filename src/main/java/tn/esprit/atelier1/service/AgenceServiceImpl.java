
package tn.esprit.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.atelier1.domain.Agence;
import tn.esprit.atelier1.repository.IAgenceRepository;
import tn.esprit.atelier1.web.dto.AgenceRequestDTO;
import tn.esprit.atelier1.web.dto.AgenceResponseDTO;
import tn.esprit.atelier1.web.mapper.AgenceMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private final IAgenceRepository agenceRepository;
    private final AgenceMapper agenceMapper;

    @Override
    public AgenceResponseDTO ajouterAgence(AgenceRequestDTO agenceDTO) {
        Agence agence = agenceMapper.toEntity(agenceDTO);
        Agence savedAgence = agenceRepository.save(agence);
        return agenceMapper.toResponseDTO(savedAgence);
    }

    @Override
    public AgenceResponseDTO modifierAgence(Long id, AgenceRequestDTO agenceDTO) {
        Agence agence = agenceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agence introuvable : " + id));

        agence.setNom(agenceDTO.nom());
        agence.setVille(agenceDTO.ville());
        agence.setAdresse(agenceDTO.adresse());
        agence.setTelephone(agenceDTO.telephone());

        Agence updatedAgence = agenceRepository.save(agence);
        return agenceMapper.toResponseDTO(updatedAgence);
    }

    @Override
    public AgenceResponseDTO recupererAgence(Long id) {
        Agence agence = agenceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agence introuvable : " + id));

        return agenceMapper.toResponseDTO(agence);
    }

    @Override
    public List<AgenceResponseDTO> recupererToutesLesAgences() {
        return agenceRepository.findAll()
                .stream()
                .map(agenceMapper::toResponseDTO)
                .toList();
    }

    @Override
    public void supprimerAgence(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new RuntimeException("Agence introuvable : " + id);
        }

        agenceRepository.deleteById(id);
    }
}
