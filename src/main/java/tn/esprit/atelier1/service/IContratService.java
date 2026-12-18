package tn.esprit.atelier1.service;

import tn.esprit.atelier1.domain.Contrat;
import java.util.List;

public interface IContratService {

    Contrat ajouterContrat(Contrat contrat);

    Contrat modifierContrat(Contrat contrat);

    Contrat recupererContrat(Long id);

    List<Contrat> recupererTousLesContrats();

    void supprimerContrat(Long id);
}