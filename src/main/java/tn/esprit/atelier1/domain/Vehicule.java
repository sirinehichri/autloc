package tn.esprit.atelier1.domain;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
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

    @ManyToOne
    Agence agence;

    @ManyToMany
    Set<Equipement> equipements;

    @OneToMany(mappedBy = "vehicule")
    Set<Reservation> reservations;
}
