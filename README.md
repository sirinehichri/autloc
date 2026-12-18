# Autloc — Application de gestion de location de véhicules

## 1. Présentation du projet

**Autloc** est une application backend développée avec Spring Boot dans le cadre d'un projet académique à ESPRIT.

L'application permet de gérer les activités d'une agence de location de véhicules : gestion des agences, véhicules, clients, employés, équipements, maintenances, réservations, contrats et paiements.

## 2. Technologies utilisées

- Java 17
- Spring Boot 4.1.1
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- MapStruct
- SpringDoc OpenAPI / Swagger
- Jakarta Persistence

## 3. Architecture du projet

Le projet adopte une architecture en couches :

```text
src/main/java/tn/esprit/atelier1/
│
├── domain/
│   ├── Entities
│   └── Enums
│
├── repository/
│   └── Spring Data JPA Repositories
│
├── service/
│   ├── Service Interfaces
│   └── Service Implementations
│
└── web/
    ├── controller/
    ├── dto/
    └── mapper/
```

### Description des couches

- **Domain :** contient les entités JPA et les énumérations.
- **Repository :** assure l'accès à la base de données.
- **Service :** contient les traitements et la logique métier.
- **Controller :** expose les API REST.
- **DTO :** définit les objets de transfert des données.
- **Mapper :** assure la conversion entre les entités et les DTOs.

## 4. Modules fonctionnels

Le projet contient neuf modules :

| Module | Fonctionnalités |
|---|---|
| Agence | Gestion des agences |
| Véhicule | Gestion des véhicules et de leurs équipements |
| Client | Gestion des clients |
| Employé | Gestion des employés et de leur agence |
| Équipement | Gestion des équipements |
| Maintenance | Gestion des maintenances des véhicules |
| Réservation | Gestion des réservations |
| Contrat | Gestion des contrats |
| Paiement | Gestion des paiements associés aux contrats |

## 5. Modèle de données

Les principales relations entre les entités sont :

- Une agence possède plusieurs véhicules.
- Une agence possède plusieurs employés.
- Un véhicule peut être associé à plusieurs équipements.
- Un véhicule peut avoir plusieurs réservations.
- Un client peut effectuer plusieurs réservations.
- Une réservation est associée à un véhicule et à un client.
- Une réservation peut être associée à un contrat.
- Un contrat peut avoir plusieurs paiements.
- Un véhicule peut avoir plusieurs maintenances.

### Énumérations

**CategorieVehicule**
- CITADINE
- BERLINE
- SUV
- UTILITAIRE

**StatutVehicule**
- DISPONIBLE
- LOUE
- MAINTENANCE

**StatutReservation**
- EN_ATTENTE
- CONFIRMEE
- ANNULEE
- TERMINEE

**RoleEmploye**
- AGENT
- MANAGER

**ModePaiement**
- CARTE
- ESPECES
- VIREMENT

## 6. DTOs et mapping

Les DTOs sont utilisés pour les échanges entre le client et l'application.

Les modules suivants utilisent des objets RequestDTO et ResponseDTO dans leurs contrôleurs :

- Agence
- Véhicule
- Client
- Employé
- Équipement
- Maintenance
- Paiement

Les contrôleurs Contrat et Réservation utilisent actuellement directement leurs entités.

Le projet contient également des DTOs pour Contrat et Réservation.

## 7. Configuration de la base de données

Base de données : `autoloc`

Configuration actuelle dans `src/main/resources/application.properties` :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/autoloc?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8081
```

Adapter les identifiants MySQL selon votre environnement.

## 8. Installation et lancement

### Prérequis

- JDK 17 ou version compatible.
- MySQL Server.
- Git.
- IntelliJ IDEA ou un autre IDE Java.

### Cloner le projet

```bash
git clone https://github.com/sirinehichri/autloc.git
```

### Créer la base de données

```sql
CREATE DATABASE autoloc;
```

### Compiler le projet

Sous Windows :

```powershell
.\mvnw.cmd clean verify
```

### Démarrer l'application

```powershell
.\mvnw.cmd spring-boot:run
```

L'application démarre sur :

`http://localhost:8081`

## 9. API REST

Les contrôleurs utilisent le préfixe :

`/api`

| Module | Endpoint |
|---|---|
| Agence | `/api/agences` |
| Véhicule | `/api/vehicules` |
| Client | `/api/clients` |
| Employé | `/api/employes` |
| Équipement | `/api/equipements` |
| Maintenance | `/api/maintenances` |
| Paiement | `/api/paiements` |
| Contrat | `/api/contrats` |
| Réservation | `/api/reservations` |

Chaque contrôleur expose actuellement les opérations CRUD : consultation de la liste, consultation par identifiant, création, modification et suppression.

## 10. Documentation Swagger

Après le démarrage de l'application :

http://localhost:8081/swagger-ui/index.html

Swagger permet de consulter et de tester les API REST.

## 11. Tests

Pour exécuter les tests automatisés :

```powershell
.\mvnw.cmd clean verify
```

Les scénarios de tests manuels et les exemples de requêtes Postman sont documentés dans `POSTMAN_TESTS.md`.

## 12. Dépôt GitHub

https://github.com/sirinehichri/autloc

## 13. Projet académique

Projet réalisé dans le cadre de la formation en cycle ingénieur informatique à ESPRIT.
