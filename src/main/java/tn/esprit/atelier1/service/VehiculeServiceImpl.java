
package tn.esprit.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import tn.esprit.atelier1.domain.Agence;
import tn.esprit.atelier1.domain.Equipement;
import tn.esprit.atelier1.domain.Vehicule;
import tn.esprit.atelier1.domain.StatutVehicule;
import tn.esprit.atelier1.domain.CategorieVehicule;

import tn.esprit.atelier1.repository.IAgenceRepository;
import tn.esprit.atelier1.repository.IEquipementRepository;
import tn.esprit.atelier1.repository.IVehiculeRepository;

import tn.esprit.atelier1.web.dto.VehiculeRequestDTO;
import tn.esprit.atelier1.web.dto.VehiculeResponseDTO;
import tn.esprit.atelier1.web.mapper.VehiculeMapper;

import java.math.BigDecimal;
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

    // ==================== CRUD ====================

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
                .orElseThrow(() -> new RuntimeException(
                        "Vehicule introuvable : " + id));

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
                .orElseThrow(() -> new RuntimeException(
                        "Vehicule introuvable : " + id));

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
                    .orElseThrow(() -> new RuntimeException(
                            "Agence introuvable"));
            vehicule.setAgence(agence);
        } else {
            vehicule.setAgence(null);
        }

        Set<Equipement> equipements = new HashSet<>();

        if (dto.equipementIds() != null) {
            for (Long equipementId : dto.equipementIds()) {
                Equipement equipement = equipementRepository.findById(equipementId)
                        .orElseThrow(() -> new RuntimeException(
                                "Equipement introuvable : " + equipementId));
                equipements.add(equipement);
            }
        }

        vehicule.setEquipements(equipements);
    }

    @Override
    public void deleteVehicule(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new RuntimeException("Vehicule introuvable : " + id);
        }

        vehiculeRepository.deleteById(id);
    }

    // ==================== RECHERCHE AVANCEE ====================

    // 1. Recherche par ville de l'agence
    @Override
    public List<VehiculeResponseDTO> rechercherParVille(String ville) {
        return vehiculeRepository.findByAgenceVille(ville)
                .stream()
                .map(vehiculeMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // 2. Recherche par statut et agence
    @Override
    public List<VehiculeResponseDTO> rechercherParStatutEtAgence(
            StatutVehicule statut, Long agenceId) {

        return vehiculeRepository
                .findByStatutAndAgenceIdAgence(statut, agenceId)
                .stream()
                .map(vehiculeMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // 3. Recherche par statut avec pagination
    @Override
    public Page<VehiculeResponseDTO> rechercherParStatutAvecPagination(
            StatutVehicule statut, Pageable pageable) {

        return vehiculeRepository.findByStatut(statut, pageable)
                .map(vehiculeMapper::toResponseDTO);
    }

    // 4. Recherche par ville et catégorie
    @Override
    public List<VehiculeResponseDTO> rechercherParVilleEtCategorie(
            String ville, CategorieVehicule categorie) {

        return vehiculeRepository
                .findByAgenceVilleAndCategorie(ville, categorie)
                .stream()
                .map(vehiculeMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // 5. Vérifier l'existence par immatriculation
    @Override
    public boolean existeParImmatriculation(String immatriculation) {
        return vehiculeRepository.existsByImmatriculation(immatriculation);
    }

    // 6. Compter les véhicules par statut
    @Override
    public long compterParStatut(StatutVehicule statut) {
        return vehiculeRepository.countByStatut(statut);
    }

    // 7. Recherche avec tarif inférieur
    @Override
    public List<VehiculeResponseDTO> rechercherTarifInferieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif)
                .stream()
                .map(vehiculeMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // 8. Recherche avec tarif supérieur
    @Override
    public List<VehiculeResponseDTO> rechercherTarifSuperieur(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif)
                .stream()
                .map(vehiculeMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // 9. Trier par tarif croissant
    @Override
    public List<VehiculeResponseDTO> trierParTarifCroissant() {
        return vehiculeRepository.findAllByOrderByTarifJournalierAsc()
                .stream()
                .map(vehiculeMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
}