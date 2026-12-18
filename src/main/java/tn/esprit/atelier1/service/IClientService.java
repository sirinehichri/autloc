
package tn.esprit.atelier1.service;

import tn.esprit.atelier1.web.dto.ClientRequestDTO;
import tn.esprit.atelier1.web.dto.ClientResponseDTO;

import java.util.List;

public interface IClientService {

    ClientResponseDTO ajouterClient(ClientRequestDTO clientDTO);

    ClientResponseDTO modifierClient(Long id, ClientRequestDTO clientDTO);

    ClientResponseDTO recupererClient(Long id);

    List<ClientResponseDTO> recupererTousLesClients();

    void supprimerClient(Long id);
}
