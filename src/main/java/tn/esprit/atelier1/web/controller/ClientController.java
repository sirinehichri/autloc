
package tn.esprit.atelier1.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.atelier1.service.IClientService;
import tn.esprit.atelier1.web.dto.ClientRequestDTO;
import tn.esprit.atelier1.web.dto.ClientResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;

    @GetMapping
    public List<ClientResponseDTO> getClients() {
        return clientService.recupererTousLesClients();
    }

    @GetMapping("/{id}")
    public ClientResponseDTO getClientById(@PathVariable Long id) {
        return clientService.recupererClient(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponseDTO addClient(@RequestBody ClientRequestDTO clientDTO) {
        return clientService.ajouterClient(clientDTO);
    }

    @PutMapping("/{id}")
    public ClientResponseDTO updateClient(
            @PathVariable Long id,
            @RequestBody ClientRequestDTO clientDTO) {
        return clientService.modifierClient(id, clientDTO);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteClient(@PathVariable Long id) {
        clientService.supprimerClient(id);
    }
}
