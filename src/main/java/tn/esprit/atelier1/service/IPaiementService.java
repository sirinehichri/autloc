package tn.esprit.atelier1.service;

import tn.esprit.atelier1.web.dto.PaiementRequestDTO;
import tn.esprit.atelier1.web.dto.PaiementResponseDTO;

import java.util.List;

public interface IPaiementService {

    PaiementResponseDTO ajouterPaiement(PaiementRequestDTO paiementDTO);

    PaiementResponseDTO modifierPaiement(Long id, PaiementRequestDTO paiementDTO);

    PaiementResponseDTO recupererPaiement(Long id);

    List<PaiementResponseDTO> recupererTousLesPaiements();

    void supprimerPaiement(Long id);
}