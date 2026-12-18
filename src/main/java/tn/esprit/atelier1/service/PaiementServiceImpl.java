package tn.esprit.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.atelier1.domain.Contrat;
import tn.esprit.atelier1.domain.Paiement;
import tn.esprit.atelier1.repository.IContratRepository;
import tn.esprit.atelier1.repository.IPaiementRepository;
import tn.esprit.atelier1.web.dto.PaiementRequestDTO;
import tn.esprit.atelier1.web.dto.PaiementResponseDTO;
import tn.esprit.atelier1.web.mapper.PaiementMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaiementServiceImpl implements IPaiementService {

    private final IPaiementRepository paiementRepository;
    private final IContratRepository contratRepository;
    private final PaiementMapper paiementMapper;

    @Override
    public PaiementResponseDTO ajouterPaiement(PaiementRequestDTO dto) {

        Paiement paiement = new Paiement();
        remplirPaiement(paiement, dto);

        Paiement saved = paiementRepository.save(paiement);

        return paiementMapper.toResponseDTO(saved);
    }

    @Override
    public PaiementResponseDTO modifierPaiement(Long id, PaiementRequestDTO dto) {

        Paiement paiement = paiementRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Paiement introuvable : " + id));

        remplirPaiement(paiement, dto);

        Paiement updated = paiementRepository.save(paiement);

        return paiementMapper.toResponseDTO(updated);
    }

    @Override
    public PaiementResponseDTO recupererPaiement(Long id) {

        Paiement paiement = paiementRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Paiement introuvable : " + id));

        return paiementMapper.toResponseDTO(paiement);
    }

    @Override
    public List<PaiementResponseDTO> recupererTousLesPaiements() {

        return paiementRepository.findAll()
                .stream()
                .map(paiementMapper::toResponseDTO)
                .toList();
    }

    @Override
    public void supprimerPaiement(Long id) {

        if (!paiementRepository.existsById(id)) {
            throw new RuntimeException("Paiement introuvable : " + id);
        }

        paiementRepository.deleteById(id);
    }

    private void remplirPaiement(Paiement paiement, PaiementRequestDTO dto) {

        paiement.setMontant(dto.montant());
        paiement.setDatePaiement(dto.datePaiement());
        paiement.setModePaiement(dto.modePaiement());

        Contrat contrat = contratRepository.findById(dto.contratId())
                .orElseThrow(() ->
                        new RuntimeException("Contrat introuvable : " + dto.contratId()));

        paiement.setContrat(contrat);
    }
}