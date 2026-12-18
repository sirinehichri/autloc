
package tn.esprit.atelier1.repository;

import tn.esprit.atelier1.domain.Vehicule;
import tn.esprit.atelier1.domain.StatutVehicule;
import tn.esprit.atelier1.domain.CategorieVehicule;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByAgenceVille(String ville);


    List<Vehicule> findByStatutAndAgenceIdAgence(
            StatutVehicule statut, Long agenceId);

    Page<Vehicule> findByStatut(
            StatutVehicule statut, Pageable pageable);

    List<Vehicule> findByAgenceVilleAndCategorie(
            String ville, CategorieVehicule categorie);

    boolean existsByImmatriculation(String immatriculation);

    long countByStatut(StatutVehicule statut);

    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    List<Vehicule> findAllByOrderByTarifJournalierAsc();
}
