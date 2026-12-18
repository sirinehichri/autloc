# Autloc — Tests des API REST avec Postman

## 1. Configuration

**Base URL :**

```text
http://localhost:8081
```

**Préfixe des API :**

```text
/api
```

Pour les requêtes contenant un corps JSON :

```text
Content-Type: application/json
```

## 2. Codes HTTP utilisés

Pour les contrôleurs utilisant RequestDTO et ResponseDTO :

| Opération | Code HTTP |
|---|---|
| GET | 200 OK |
| POST | 201 Created |
| PUT | 200 OK |
| DELETE | 204 No Content |

Pour Contrat et Réservation, les méthodes POST, PUT et DELETE ne définissent pas explicitement de statut HTTP. Elles utilisent donc les statuts Spring par défaut.

## 3. Module Agence

Base endpoint : `/api/agences`

| Test | Méthode | URL | Résultat attendu |
|---|---|---|---|
| 1 | GET | `/api/agences` | Liste des agences |
| 2 | GET | `/api/agences/1` | Agence avec ID 1 |
| 3 | POST | `/api/agences` | Création d'une agence |
| 4 | PUT | `/api/agences/1` | Modification de l'agence |
| 5 | DELETE | `/api/agences/1` | Suppression de l'agence |

### POST — Créer une agence

```json
{
  "nom": "Agence Tunis Centre",
  "ville": "Tunis",
  "adresse": "123 Avenue Habib Bourguiba",
  "telephone": "71234567"
}
```

Résultat attendu : `201 Created`.

### PUT — Modifier une agence

```json
{
  "nom": "Agence Tunis Nord",
  "ville": "Tunis",
  "adresse": "45 Rue de Marseille",
  "telephone": "71234568"
}
```

Résultat attendu : `200 OK`.

## 4. Module Véhicule

Base endpoint : `/api/vehicules`

| Test | Méthode | URL | Résultat attendu |
|---|---|---|---|
| 6 | GET | `/api/vehicules` | Liste des véhicules |
| 7 | GET | `/api/vehicules/1` | Véhicule avec ID 1 |
| 8 | POST | `/api/vehicules` | Création d'un véhicule |
| 9 | PUT | `/api/vehicules/1` | Modification d'un véhicule |
| 10 | DELETE | `/api/vehicules/1` | Suppression d'un véhicule |

### POST — Créer un véhicule

```json
{
  "immatriculation": "123TU4567",
  "marque": "Renault",
  "modele": "Clio",
  "categorie": "CITADINE",
  "tarifJournalier": 80.00,
  "statut": "DISPONIBLE",
  "agenceId": 1,
  "equipementIds": [1, 2]
}
```

Les valeurs d'agence et d'équipements doivent correspondre à des identifiants existants.

### PUT — Modifier un véhicule

```json
{
  "immatriculation": "123TU4567",
  "marque": "Renault",
  "modele": "Clio 5",
  "categorie": "CITADINE",
  "tarifJournalier": 90.00,
  "statut": "DISPONIBLE",
  "agenceId": 1,
  "equipementIds": [1, 2]
}
```

## 5. Module Client

Base endpoint : `/api/clients`

| Test | Méthode | URL | Résultat attendu |
|---|---|---|---|
| 11 | GET | `/api/clients` | Liste des clients |
| 12 | GET | `/api/clients/1` | Client avec ID 1 |
| 13 | POST | `/api/clients` | Création d'un client |
| 14 | PUT | `/api/clients/1` | Modification d'un client |
| 15 | DELETE | `/api/clients/1` | Suppression d'un client |

### POST — Créer un client

```json
{
  "nom": "Dupont",
  "prenom": "Jean",
  "email": "jean.dupont@example.com",
  "telephone": "98765432",
  "numPermis": "ABC123456",
  "dateInscription": "2026-12-18"
}
```

### PUT — Modifier un client

```json
{
  "nom": "Dupont",
  "prenom": "Jean-Pierre",
  "email": "jean.pierre@example.com",
  "telephone": "98765433",
  "numPermis": "ABC123456",
  "dateInscription": "2026-12-18"
}
```

## 6. Module Employé

Base endpoint : `/api/employes`

| Test | Méthode | URL | Résultat attendu |
|---|---|---|---|
| 16 | GET | `/api/employes` | Liste des employés |
| 17 | GET | `/api/employes/1` | Employé avec ID 1 |
| 18 | POST | `/api/employes` | Création d'un employé |
| 19 | PUT | `/api/employes/1` | Modification d'un employé |
| 20 | DELETE | `/api/employes/1` | Suppression d'un employé |

### POST — Créer un employé

```json
{
  "nom": "Ben Ali",
  "prenom": "Ahmed",
  "role": "MANAGER",
  "agenceId": 1
}
```

Valeurs possibles du rôle :

- AGENT
- MANAGER

## 7. Module Équipement

Base endpoint : `/api/equipements`

| Test | Méthode | URL | Résultat attendu |
|---|---|---|---|
| 21 | GET | `/api/equipements` | Liste des équipements |
| 22 | GET | `/api/equipements/1` | Équipement avec ID 1 |
| 23 | POST | `/api/equipements` | Création d'un équipement |
| 24 | PUT | `/api/equipements/1` | Modification d'un équipement |
| 25 | DELETE | `/api/equipements/1` | Suppression d'un équipement |

### POST — Créer un équipement

```json
{
  "libelle": "Climatisation"
}
```

## 8. Module Maintenance

Base endpoint : `/api/maintenances`

| Test | Méthode | URL | Résultat attendu |
|---|---|---|---|
| 26 | GET | `/api/maintenances` | Liste des maintenances |
| 27 | GET | `/api/maintenances/1` | Maintenance avec ID 1 |
| 28 | POST | `/api/maintenances` | Création d'une maintenance |
| 29 | PUT | `/api/maintenances/1` | Modification d'une maintenance |
| 30 | DELETE | `/api/maintenances/1` | Suppression d'une maintenance |

### POST — Créer une maintenance

```json
{
  "dateDebut": "2026-12-20",
  "dateFin": "2026-12-22",
  "description": "Révision générale du véhicule",
  "vehiculeId": 1
}
```

## 9. Module Paiement

Base endpoint : `/api/paiements`

| Test | Méthode | URL | Résultat attendu |
|---|---|---|---|
| 31 | GET | `/api/paiements` | Liste des paiements |
| 32 | GET | `/api/paiements/1` | Paiement avec ID 1 |
| 33 | POST | `/api/paiements` | Création d'un paiement |
| 34 | PUT | `/api/paiements/1` | Modification d'un paiement |
| 35 | DELETE | `/api/paiements/1` | Suppression d'un paiement |

### POST — Créer un paiement

```json
{
  "montant": 250.00,
  "datePaiement": "2026-12-18",
  "modePaiement": "CARTE",
  "contratId": 1
}
```

Valeurs possibles du mode de paiement :

- CARTE
- ESPECES
- VIREMENT

## 10. Module Contrat

Base endpoint : `/api/contrats`

| Test | Méthode | URL | Résultat attendu |
|---|---|---|---|
| 36 | GET | `/api/contrats` | Liste des contrats |
| 37 | GET | `/api/contrats/1` | Contrat avec ID 1 |
| 38 | POST | `/api/contrats` | Création d'un contrat |
| 39 | PUT | `/api/contrats/1` | Modification d'un contrat |
| 40 | DELETE | `/api/contrats/1` | Suppression d'un contrat |

### POST — Créer un contrat

Le contrôleur reçoit directement une entité `Contrat`.

```json
{
  "dateSignature": "2026-12-18",
  "montantTotal": 500.00,
  "valide": true
}
```

La relation avec une réservation est définie dans l'entité par une association OneToOne. Le corps JSON ci-dessus ne demande pas cette association.

## 11. Module Réservation

Base endpoint : `/api/reservations`

| Test | Méthode | URL | Résultat attendu |
|---|---|---|---|
| 41 | GET | `/api/reservations` | Liste des réservations |
| 42 | GET | `/api/reservations/1` | Réservation avec ID 1 |
| 43 | POST | `/api/reservations` | Création d'une réservation |
| 44 | PUT | `/api/reservations/1` | Modification d'une réservation |
| 45 | DELETE | `/api/reservations/1` | Suppression d'une réservation |

### POST — Créer une réservation

Le contrôleur reçoit directement une entité `Reservation`.

```json
{
  "dateDebut": "2026-12-20",
  "dateFin": "2026-12-25",
  "statut": "CONFIRMEE",
  "vehicule": {
    "idVehicule": 1
  },
  "client": {
    "idClient": 1
  }
}
```

Les valeurs des identifiants doivent correspondre à des entités existantes.

Valeurs possibles du statut :

- EN_ATTENTE
- CONFIRMEE
- ANNULEE
- TERMINEE

## 12. Vérifications complémentaires

Pour chaque requête, vérifier :

1. Le code HTTP retourné.
2. Le contenu JSON de la réponse.
3. La cohérence des identifiants.
4. L'enregistrement des données dans MySQL.
5. Le bon fonctionnement des relations entre les entités.
6. Le comportement en cas d'identifiant inexistant.
7. Les erreurs éventuelles lors des suppressions d'entités liées.

**Important :** les codes de succès indiqués correspondent aux annotations des contrôleurs. Les résultats réels dépendent également du fonctionnement des services, des données présentes dans MySQL et des gestionnaires d'erreurs.

## 13. Recherche avancée — Exercices 1 à 4

Les recherches personnalisées par véhicule, client, réservation et employé doivent être documentées séparément des routes CRUD.

Leurs endpoints et leurs résultats doivent être confirmés à partir des contrôleurs, interfaces de services et repositories avant d'être ajoutés à cette documentation.

## 14. Conclusion

Cette collection Postman permet de tester les opérations CRUD des neuf modules de l'application Autloc et de vérifier les échanges entre les contrôleurs, les services, les repositories et la base de données MySQL.
