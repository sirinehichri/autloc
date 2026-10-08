package tn.esprit.atelier1.repository;

import tn.esprit.atelier1.domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
}
