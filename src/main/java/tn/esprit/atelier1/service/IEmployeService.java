
package tn.esprit.atelier1.service;

import tn.esprit.atelier1.web.dto.EmployeRequestDTO;
import tn.esprit.atelier1.web.dto.EmployeResponseDTO;

import java.util.List;

public interface IEmployeService {

    EmployeResponseDTO ajouterEmploye(EmployeRequestDTO employeDTO);

    EmployeResponseDTO modifierEmploye(Long id, EmployeRequestDTO employeDTO);

    EmployeResponseDTO recupererEmploye(Long id);

    List<EmployeResponseDTO> recupererTousLesEmployes();

    void supprimerEmploye(Long id);
}
