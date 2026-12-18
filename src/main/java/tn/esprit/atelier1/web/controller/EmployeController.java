
package tn.esprit.atelier1.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.atelier1.service.IEmployeService;
import tn.esprit.atelier1.web.dto.EmployeRequestDTO;
import tn.esprit.atelier1.web.dto.EmployeResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
@RequiredArgsConstructor
public class EmployeController {

    private final IEmployeService employeService;

    @GetMapping
    public List<EmployeResponseDTO> getEmployes() {
        return employeService.recupererTousLesEmployes();
    }

    @GetMapping("/{id}")
    public EmployeResponseDTO getEmployeById(@PathVariable Long id) {
        return employeService.recupererEmploye(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeResponseDTO addEmploye(@RequestBody EmployeRequestDTO employeDTO) {
        return employeService.ajouterEmploye(employeDTO);
    }

    @PutMapping("/{id}")
    public EmployeResponseDTO updateEmploye(
            @PathVariable Long id,
            @RequestBody EmployeRequestDTO employeDTO) {
        return employeService.modifierEmploye(id, employeDTO);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmploye(@PathVariable Long id) {
        employeService.supprimerEmploye(id);
    }
}
