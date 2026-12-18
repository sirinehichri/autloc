
package tn.esprit.atelier1.service;

import tn.esprit.atelier1.web.dto.VehiculeRequestDTO;
import tn.esprit.atelier1.web.dto.VehiculeResponseDTO;

import java.util.List;

public interface IVehiculeService {

    List<VehiculeResponseDTO> getAllVehicules();

    VehiculeResponseDTO getVehiculeById(Long id);

    VehiculeResponseDTO addVehicule(VehiculeRequestDTO vehiculeDTO);

    VehiculeResponseDTO updateVehicule(Long id, VehiculeRequestDTO vehiculeDTO);

    void deleteVehicule(Long id);
}
