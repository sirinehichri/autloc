
package tn.esprit.atelier1.repository;

import tn.esprit.atelier1.domain.Contrat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IContratRepository extends JpaRepository<Contrat, Long> {
}
