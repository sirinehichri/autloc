
package tn.esprit.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.atelier1.domain.Agence;
import tn.esprit.atelier1.domain.Equipement;
import tn.esprit.atelier1.domain.Vehicule;
import tn.esprit.atelier1.repository.IAgenceRepository;
import tn.esprit.atelier1.repository.IEquipementRepository;
import tn.esprit.atelier1.repository.IVehiculeRepository;
import tn.esprit.atelier1.web.dto.VehiculeRequestDTO;
import tn.esprit.atelier1.web.dto.VehiculeResponseDTO;
import tn.esprit.atelier1.web.mapper.VehiculeMapper;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public List<VehiculeResponseDTO> getAllVehicules() {
        return vehiculeRepository.findAll()
                .stream()
                .map(vehiculeMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public VehiculeResponseDTO getVehiculeById(Long id) {
        Vehicule vehicule = vehiculeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Véhicule introuvable : " + id));

        return vehiculeMapper.toResponseDTO(vehicule);
    }

    @Override
    public VehiculeResponseDTO addVehicule(VehiculeRequestDTO dto) {
        Vehicule vehicule = new Vehicule();
        remplirVehicule(vehicule, dto);

        Vehicule savedVehicule = vehiculeRepository.save(vehicule);
        return vehiculeMapper.toResponseDTO(savedVehicule);
    }

    @Override
    public VehiculeResponseDTO updateVehicule(Long id, VehiculeRequestDTO dto) {
        Vehicule vehicule = vehiculeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Véhicule introuvable : " + id));

        remplirVehicule(vehicule, dto);

        Vehicule updatedVehicule = vehiculeRepository.save(vehicule);
        return vehiculeMapper.toResponseDTO(updatedVehicule);
    }

    private void remplirVehicule(Vehicule vehicule, VehiculeRequestDTO dto) {
        vehicule.setImmatriculation(dto.immatriculation());
        vehicule.setMarque(dto.marque());
        vehicule.setModele(dto.modele());
        vehicule.setCategorie(dto.categorie());
        vehicule.setTarifJournalier(dto.tarifJournalier());
        vehicule.setStatut(dto.statut());

        if (dto.agenceId() != null) {
            Agence agence = agenceRepository.findById(dto.agenceId())
                    .orElseThrow(() -> new RuntimeException("Agence introuvable"));
            vehicule.setAgence(agence);
        } else {
            vehicule.setAgence(null);
        }

        Set<Equipement> equipements = new HashSet<>();

        if (dto.equipementIds() != null) {
            for (Long equipementId : dto.equipementIds()) {
                Equipement equipement = equipementRepository.findById(equipementId)
                        .orElseThrow(() -> new RuntimeException(
                                "Équipement introuvable : " + equipementId));
                equipements.add(equipement);
            }
        }

        vehicule.setEquipements(equipements);
    }

    @Override
    public void deleteVehicule(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new RuntimeException("Véhicule introuvable : " + id);
        }

        vehiculeRepository.deleteById(id);
    }
}
