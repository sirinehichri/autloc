
package tn.esprit.atelier1.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.atelier1.service.IAgenceService;
import tn.esprit.atelier1.web.dto.AgenceRequestDTO;
import tn.esprit.atelier1.web.dto.AgenceResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;

    @GetMapping
    public List<AgenceResponseDTO> getAgences() {
        return agenceService.recupererToutesLesAgences();
    }

    @GetMapping("/{id}")
    public AgenceResponseDTO getAgenceById(@PathVariable Long id) {
        return agenceService.recupererAgence(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceResponseDTO addAgence(@RequestBody AgenceRequestDTO agenceDTO) {
        return agenceService.ajouterAgence(agenceDTO);
    }

    @PutMapping("/{id}")
    public AgenceResponseDTO updateAgence(
            @PathVariable Long id,
            @RequestBody AgenceRequestDTO agenceDTO) {
        return agenceService.modifierAgence(id, agenceDTO);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAgence(@PathVariable Long id) {
        agenceService.supprimerAgence(id);
    }
}
