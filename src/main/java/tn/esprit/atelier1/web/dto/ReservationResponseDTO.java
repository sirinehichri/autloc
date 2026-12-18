package tn.esprit.atelier1.web.dto;

import tn.esprit.atelier1.domain.StatutReservation;
import java.time.LocalDate;

public record ReservationResponseDTO(
        Long idReservation,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        VehiculeDTO vehicule,
        ClientDTO client,
        ContratDTO contrat
) {
    public record VehiculeDTO(Long idVehicule, String immatriculation, String marque, String modele) {}
    public record ClientDTO(Long idClient, String nom, String prenom) {}
    public record ContratDTO(Long idContrat) {}
}