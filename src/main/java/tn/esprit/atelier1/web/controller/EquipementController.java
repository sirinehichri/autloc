
package tn.esprit.atelier1.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.atelier1.service.IEquipementService;
import tn.esprit.atelier1.web.dto.EquipementRequestDTO;
import tn.esprit.atelier1.web.dto.EquipementResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
@RequiredArgsConstructor
public class EquipementController {

    private final IEquipementService equipementService;

    @GetMapping
    public List<EquipementResponseDTO> getEquipements() {
        return equipementService.recupererTousLesEquipements();
    }

    @GetMapping("/{id}")
    public EquipementResponseDTO getEquipementById(@PathVariable Long id) {
        return equipementService.recupererEquipement(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementResponseDTO addEquipement(
            @RequestBody EquipementRequestDTO equipementDTO) {
        return equipementService.ajouterEquipement(equipementDTO);
    }

    @PutMapping("/{id}")
    public EquipementResponseDTO updateEquipement(
            @PathVariable Long id,
            @RequestBody EquipementRequestDTO equipementDTO) {
        return equipementService.modifierEquipement(id, equipementDTO);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEquipement(@PathVariable Long id) {
        equipementService.supprimerEquipement(id);
    }
}
