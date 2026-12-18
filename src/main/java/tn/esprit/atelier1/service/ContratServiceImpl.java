package tn.esprit.atelier1.service;

import tn.esprit.atelier1.domain.Contrat;
import tn.esprit.atelier1.repository.IContratRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContratServiceImpl implements IContratService {

    private final IContratRepository contratRepository;

    public ContratServiceImpl(IContratRepository contratRepository) {
        this.contratRepository = contratRepository;
    }

    @Override
    public Contrat ajouterContrat(Contrat contrat) {
        return contratRepository.save(contrat);
    }

    @Override
    public Contrat modifierContrat(Contrat contrat) {
        return contratRepository.save(contrat);
    }

    @Override
    public Contrat recupererContrat(Long id) {
        return contratRepository.findById(id).orElse(null);
    }

    @Override
    public List<Contrat> recupererTousLesContrats() {
        return contratRepository.findAll();
    }

    @Override
    public void supprimerContrat(Long id) {
        contratRepository.deleteById(id);
    }
}