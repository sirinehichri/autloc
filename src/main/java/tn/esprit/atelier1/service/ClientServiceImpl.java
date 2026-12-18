
package tn.esprit.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.atelier1.domain.Client;
import tn.esprit.atelier1.repository.IClientRepository;
import tn.esprit.atelier1.web.dto.ClientRequestDTO;
import tn.esprit.atelier1.web.dto.ClientResponseDTO;
import tn.esprit.atelier1.web.mapper.ClientMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService {

    private final IClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public ClientResponseDTO ajouterClient(ClientRequestDTO clientDTO) {
        Client client = clientMapper.toEntity(clientDTO);
        Client savedClient = clientRepository.save(client);
        return clientMapper.toResponseDTO(savedClient);
    }

    @Override
    public ClientResponseDTO modifierClient(Long id, ClientRequestDTO clientDTO) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable : " + id));

        client.setNom(clientDTO.nom());
        client.setPrenom(clientDTO.prenom());
        client.setEmail(clientDTO.email());
        client.setTelephone(clientDTO.telephone());
        client.setNumPermis(clientDTO.numPermis());
        client.setDateInscription(clientDTO.dateInscription());

        Client updatedClient = clientRepository.save(client);
        return clientMapper.toResponseDTO(updatedClient);
    }

    @Override
    public ClientResponseDTO recupererClient(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable : " + id));

        return clientMapper.toResponseDTO(client);
    }

    @Override
    public List<ClientResponseDTO> recupererTousLesClients() {
        return clientRepository.findAll()
                .stream()
                .map(clientMapper::toResponseDTO)
                .toList();
    }

    @Override
    public void supprimerClient(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new RuntimeException("Client introuvable : " + id);
        }

        clientRepository.deleteById(id);
    }
}
