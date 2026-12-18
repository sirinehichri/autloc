package tn.esprit.atelier1.service;

import tn.esprit.atelier1.web.dto.MaintenanceRequestDTO;
import tn.esprit.atelier1.web.dto.MaintenanceResponseDTO;

import java.util.List;

public interface IMaintenanceService {

    MaintenanceResponseDTO ajouterMaintenance(MaintenanceRequestDTO maintenanceDTO);

    MaintenanceResponseDTO modifierMaintenance(Long id, MaintenanceRequestDTO maintenanceDTO);

    MaintenanceResponseDTO recupererMaintenance(Long id);

    List<MaintenanceResponseDTO> recupererToutesLesMaintenances();

    void supprimerMaintenance(Long id);
}