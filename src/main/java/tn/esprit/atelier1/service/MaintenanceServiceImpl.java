package tn.esprit.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.atelier1.domain.Maintenance;
import tn.esprit.atelier1.domain.Vehicule;
import tn.esprit.atelier1.repository.IMaintenanceRepository;
import tn.esprit.atelier1.repository.IVehiculeRepository;
import tn.esprit.atelier1.web.dto.MaintenanceRequestDTO;
import tn.esprit.atelier1.web.dto.MaintenanceResponseDTO;
import tn.esprit.atelier1.web.mapper.MaintenanceMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceService {

    private final IMaintenanceRepository maintenanceRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final MaintenanceMapper maintenanceMapper;

    @Override
    public MaintenanceResponseDTO ajouterMaintenance(MaintenanceRequestDTO dto) {

        Maintenance maintenance = new Maintenance();

        remplirMaintenance(maintenance, dto);

        Maintenance saved = maintenanceRepository.save(maintenance);

        return maintenanceMapper.toResponseDTO(saved);
    }

    @Override
    public MaintenanceResponseDTO modifierMaintenance(Long id, MaintenanceRequestDTO dto) {

        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Maintenance introuvable : " + id));

        remplirMaintenance(maintenance, dto);

        Maintenance updated = maintenanceRepository.save(maintenance);

        return maintenanceMapper.toResponseDTO(updated);
    }

    @Override
    public MaintenanceResponseDTO recupererMaintenance(Long id) {

        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Maintenance introuvable : " + id));

        return maintenanceMapper.toResponseDTO(maintenance);
    }

    @Override
    public List<MaintenanceResponseDTO> recupererToutesLesMaintenances() {

        return maintenanceRepository.findAll()
                .stream()
                .map(maintenanceMapper::toResponseDTO)
                .toList();
    }

    @Override
    public void supprimerMaintenance(Long id) {

        if (!maintenanceRepository.existsById(id)) {
            throw new RuntimeException("Maintenance introuvable : " + id);
        }

        maintenanceRepository.deleteById(id);
    }

    private void remplirMaintenance(
            Maintenance maintenance,
            MaintenanceRequestDTO dto) {

        maintenance.setDateDebut(dto.dateDebut());
        maintenance.setDateFin(dto.dateFin());
        maintenance.setDescription(dto.description());

        Vehicule vehicule = vehiculeRepository.findById(dto.vehiculeId())
                .orElseThrow(() ->
                        new RuntimeException("Véhicule introuvable : " + dto.vehiculeId()));

        maintenance.setVehicule(vehicule);
    }
}