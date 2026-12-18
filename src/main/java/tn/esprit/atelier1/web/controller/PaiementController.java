package tn.esprit.atelier1.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.atelier1.service.IPaiementService;
import tn.esprit.atelier1.web.dto.PaiementRequestDTO;
import tn.esprit.atelier1.web.dto.PaiementResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
public class PaiementController {

    private final IPaiementService paiementService;

    @GetMapping
    public List<PaiementResponseDTO> getPaiements() {
        return paiementService.recupererTousLesPaiements();
    }

    @GetMapping("/{id}")
    public PaiementResponseDTO getPaiementById(@PathVariable Long id) {
        return paiementService.recupererPaiement(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PaiementResponseDTO addPaiement(
            @RequestBody PaiementRequestDTO paiementDTO) {
        return paiementService.ajouterPaiement(paiementDTO);
    }

    @PutMapping("/{id}")
    public PaiementResponseDTO updatePaiement(
            @PathVariable Long id,
            @RequestBody PaiementRequestDTO paiementDTO) {
        return paiementService.modifierPaiement(id, paiementDTO);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePaiement(@PathVariable Long id) {
        paiementService.supprimerPaiement(id);
    }
}