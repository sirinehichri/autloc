package tn.esprit.atelier1.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.atelier1.service.IMaintenanceService;
import tn.esprit.atelier1.web.dto.MaintenanceRequestDTO;
import tn.esprit.atelier1.web.dto.MaintenanceResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/maintenances")
@RequiredArgsConstructor
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    @GetMapping
    public List<MaintenanceResponseDTO> getMaintenances() {
        return maintenanceService.recupererToutesLesMaintenances();
    }

    @GetMapping("/{id}")
    public MaintenanceResponseDTO getMaintenanceById(@PathVariable Long id) {
        return maintenanceService.recupererMaintenance(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceResponseDTO addMaintenance(
            @RequestBody MaintenanceRequestDTO maintenanceDTO) {
        return maintenanceService.ajouterMaintenance(maintenanceDTO);
    }

    @PutMapping("/{id}")
    public MaintenanceResponseDTO updateMaintenance(
            @PathVariable Long id,
            @RequestBody MaintenanceRequestDTO maintenanceDTO) {
        return maintenanceService.modifierMaintenance(id, maintenanceDTO);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMaintenance(@PathVariable Long id) {
        maintenanceService.supprimerMaintenance(id);
    }
}