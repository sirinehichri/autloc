
package tn.esprit.atelier1.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;

import tn.esprit.atelier1.domain.StatutVehicule;
import tn.esprit.atelier1.domain.CategorieVehicule;
import tn.esprit.atelier1.service.IVehiculeService;
import tn.esprit.atelier1.web.dto.VehiculeRequestDTO;
import tn.esprit.atelier1.web.dto.VehiculeResponseDTO;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    // ==================== CRUD ====================

    @GetMapping
    public List<VehiculeResponseDTO> getVehicules() {
        return vehiculeService.getAllVehicules();
    }

    @GetMapping("/{id}")
    public VehiculeResponseDTO getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeResponseDTO addVehicule(
            @RequestBody VehiculeRequestDTO vehiculeDTO) {
        return vehiculeService.addVehicule(vehiculeDTO);
    }

    @PutMapping("/{id}")
    public VehiculeResponseDTO updateVehicule(
            @PathVariable Long id,
            @RequestBody VehiculeRequestDTO vehiculeDTO) {
        return vehiculeService.updateVehicule(id, vehiculeDTO);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    // ==================== RECHERCHE AVANCEE ====================

    // 1. Rechercher par ville de l'agence
    @GetMapping("/recherche/ville")
    public List<VehiculeResponseDTO> rechercherParVille(
            @RequestParam String ville) {
        return vehiculeService.rechercherParVille(ville);
    }

    // 2. Rechercher par statut et agence
    @GetMapping("/recherche/statut-agence")
    public List<VehiculeResponseDTO> rechercherParStatutEtAgence(
            @RequestParam StatutVehicule statut,
            @RequestParam Long agenceId) {
        return vehiculeService.rechercherParStatutEtAgence(statut, agenceId);
    }

    // 3. Rechercher par statut avec pagination
    @GetMapping("/recherche/pagination")
    public Page<VehiculeResponseDTO> rechercherParStatutAvecPagination(
            @RequestParam StatutVehicule statut,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size);

        return vehiculeService.rechercherParStatutAvecPagination(statut, pageable);
    }

    // 4. Rechercher par ville et catégorie
    @GetMapping("/recherche/ville-categorie")
    public List<VehiculeResponseDTO> rechercherParVilleEtCategorie(
            @RequestParam String ville,
            @RequestParam CategorieVehicule categorie) {
        return vehiculeService.rechercherParVilleEtCategorie(ville, categorie);
    }

    // 5. Vérifier l'existence par immatriculation
    @GetMapping("/recherche/existe")
    public boolean existeParImmatriculation(
            @RequestParam String immatriculation) {
        return vehiculeService.existeParImmatriculation(immatriculation);
    }

    // 6. Compter par statut
    @GetMapping("/recherche/count")
    public long compterParStatut(@RequestParam StatutVehicule statut) {
        return vehiculeService.compterParStatut(statut);
    }

    // 7. Rechercher par tarif inférieur
    @GetMapping("/recherche/tarif-inferieur")
    public List<VehiculeResponseDTO> rechercherTarifInferieur(
            @RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifInferieur(tarif);
    }

    // 8. Rechercher par tarif supérieur
    @GetMapping("/recherche/tarif-superieur")
    public List<VehiculeResponseDTO> rechercherTarifSuperieur(
            @RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieur(tarif);
    }

    // 9. Trier par tarif croissant
    @GetMapping("/recherche/tri-tarif")
    public List<VehiculeResponseDTO> trierParTarifCroissant() {
        return vehiculeService.trierParTarifCroissant();
    }
}
