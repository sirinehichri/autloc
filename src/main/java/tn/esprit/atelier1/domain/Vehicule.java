package tn.esprit.atelier1.domain;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVehicule;

    private String immatriculation;
    private String marque;
    private String modele;

    @Enumerated(value = EnumType.STRING)// les valeurs s'affiche en bd
    private CategorieVehicule categorie;

    private BigDecimal tarifJournalier;

    @Enumerated(value = EnumType.STRING)
    private StatutVehicule statut;
}
