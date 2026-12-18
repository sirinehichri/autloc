
package tn.esprit.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.atelier1.domain.Agence;
import tn.esprit.atelier1.domain.Employe;
import tn.esprit.atelier1.repository.IAgenceRepository;
import tn.esprit.atelier1.repository.IEmployeRepository;
import tn.esprit.atelier1.web.dto.EmployeRequestDTO;
import tn.esprit.atelier1.web.dto.EmployeResponseDTO;
import tn.esprit.atelier1.web.mapper.EmployeMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private final IEmployeRepository employeRepository;
    private final IAgenceRepository agenceRepository;
    private final EmployeMapper employeMapper;

    @Override
    public EmployeResponseDTO ajouterEmploye(EmployeRequestDTO employeDTO) {
        Employe employe = new Employe();
        remplirEmploye(employe, employeDTO);

        Employe savedEmploye = employeRepository.save(employe);
        return employeMapper.toResponseDTO(savedEmploye);
    }

    @Override
    public EmployeResponseDTO modifierEmploye(Long id, EmployeRequestDTO employeDTO) {
        Employe employe = employeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employe introuvable : " + id));

        remplirEmploye(employe, employeDTO);

        Employe updatedEmploye = employeRepository.save(employe);
        return employeMapper.toResponseDTO(updatedEmploye);
    }

    @Override
    public EmployeResponseDTO recupererEmploye(Long id) {
        Employe employe = employeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employe introuvable : " + id));

        return employeMapper.toResponseDTO(employe);
    }

    @Override
    public List<EmployeResponseDTO> recupererTousLesEmployes() {
        return employeRepository.findAll()
                .stream()
                .map(employeMapper::toResponseDTO)
                .toList();
    }

    @Override
    public void supprimerEmploye(Long id) {
        if (!employeRepository.existsById(id)) {
            throw new RuntimeException("Employe introuvable : " + id);
        }

        employeRepository.deleteById(id);
    }

    private void remplirEmploye(Employe employe, EmployeRequestDTO employeDTO) {
        employe.setNom(employeDTO.nom());
        employe.setPrenom(employeDTO.prenom());
        employe.setRole(employeDTO.role());

        if (employeDTO.agenceId() != null) {
            Agence agence = agenceRepository.findById(employeDTO.agenceId())
                    .orElseThrow(() -> new RuntimeException(
                            "Agence introuvable : " + employeDTO.agenceId()
                    ));
            employe.setAgence(agence);
        } else {
            employe.setAgence(null);
        }
    }
}
