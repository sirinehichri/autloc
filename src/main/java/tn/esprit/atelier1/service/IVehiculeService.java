
package tn.esprit.atelier1.service;

import tn.esprit.atelier1.domain.CategorieVehicule;
import tn.esprit.atelier1.domain.StatutVehicule;
import tn.esprit.atelier1.web.dto.VehiculeRequestDTO;
import tn.esprit.atelier1.web.dto.VehiculeResponseDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    // CRUD
    List<VehiculeResponseDTO> getAllVehicules();

    VehiculeResponseDTO getVehiculeById(Long id);

    VehiculeResponseDTO addVehicule(VehiculeRequestDTO vehiculeDTO);

    VehiculeResponseDTO updateVehicule(Long id, VehiculeRequestDTO vehiculeDTO);

    void deleteVehicule(Long id);

    // Recherche avancée — Exercice 1
    List<VehiculeResponseDTO> rechercherParVille(String ville);

    List<VehiculeResponseDTO> rechercherParStatutEtAgence(
            StatutVehicule statut, Long agenceId);

    Page<VehiculeResponseDTO> rechercherParStatutAvecPagination(
            StatutVehicule statut, Pageable pageable);

    List<VehiculeResponseDTO> rechercherParVilleEtCategorie(
            String ville, CategorieVehicule categorie);

    boolean existeParImmatriculation(String immatriculation);

    long compterParStatut(StatutVehicule statut);

    List<VehiculeResponseDTO> rechercherTarifInferieur(BigDecimal tarif);

    List<VehiculeResponseDTO> rechercherTarifSuperieur(BigDecimal tarif);

    List<VehiculeResponseDTO> trierParTarifCroissant();
}
