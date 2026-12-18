
package tn.esprit.atelier1.repository;

import tn.esprit.atelier1.domain.Agence;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAgenceRepository extends JpaRepository<Agence, Long> {
}
