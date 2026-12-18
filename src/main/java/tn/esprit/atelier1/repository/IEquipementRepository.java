
package tn.esprit.atelier1.repository;

import tn.esprit.atelier1.domain.Equipement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IEquipementRepository extends JpaRepository<Equipement, Long> {
}
