
package tn.esprit.atelier1.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.atelier1.domain.Contrat;
import tn.esprit.atelier1.service.IContratService;

import java.util.List;

@RestController
@RequestMapping("/api/contrats")
@RequiredArgsConstructor
public class ContratController {

    private final IContratService contratService;

    @GetMapping
    public List<Contrat> getContrats() {
        return contratService.recupererTousLesContrats();
    }

    @GetMapping("/{id}")
    public Contrat getContratById(@PathVariable Long id) {
        return contratService.recupererContrat(id);
    }

    @PostMapping
    public Contrat addContrat(@RequestBody Contrat contrat) {
        return contratService.ajouterContrat(contrat);
    }

    @PutMapping("/{id}")
    public Contrat updateContrat(
            @PathVariable Long id,
            @RequestBody Contrat contrat) {
        contrat.setIdContrat(id);
        return contratService.modifierContrat(contrat);
    }

    @DeleteMapping("/{id}")
    public void deleteContrat(@PathVariable Long id) {
        contratService.supprimerContrat(id);
    }
}
