package tn.esprit.atelier1.service;

import tn.esprit.atelier1.domain.Vehicule;
import java.util.List;

public interface IVehiculeService {
    List<Vehicule> getAllVehicules();
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule getVehiculeById(Long id);
    void deleteVehicule(Long id);
}