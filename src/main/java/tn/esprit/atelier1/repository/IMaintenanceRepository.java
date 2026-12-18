package tn.esprit.atelier1.repository;

import tn.esprit.atelier1.domain.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMaintenanceRepository extends JpaRepository<Maintenance, Long> {
}