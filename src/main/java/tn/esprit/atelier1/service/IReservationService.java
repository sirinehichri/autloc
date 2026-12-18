package tn.esprit.atelier1.service;

import tn.esprit.atelier1.domain.Reservation;
import java.util.List;

public interface IReservationService {

    Reservation ajouterReservation(Reservation reservation);

    Reservation modifierReservation(Reservation reservation);

    Reservation recupererReservation(Long id);

    List<Reservation> recupererToutesLesReservations();

    void supprimerReservation(Long id);
}