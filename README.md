# CabinetPilot

Application web de gestion de cabinet médical : rendez-vous, dossiers médicaux, consultations et tableaux de bord pour les patients, les médecins et le personnel.

## Fonctionnalités

- **Authentification** avec trois rôles : patient, médecin, staff
- **Patient** : prise et suivi de rendez-vous, tableau de bord, gestion du profil
- **Médecin** : gestion des créneaux et des rendez-vous, consultations (diagnostic, ordonnance, traitements), dossiers médicaux, liste des patients
- **Staff** : gestion des rendez-vous et des créneaux, tableau de bord
- **Visiteur** : pages publiques du cabinet

## Technologies

- **Backend** : Spring Boot 4, Java 17, Spring Data JPA, API REST 
- **Base de données** : PostgreSQL
- **Frontend** : Angular 20

## Structure

```
CabinetPilot/
├── Backend/    API Spring Boot (controllers, services, repositories, entities)
└── frontend/   Application Angular (modules par rôle : doctor, patient, staff, visitor)
```

## Lancer le projet

Prérequis : Java 17, Maven (ou le `mvnw` fourni), Node.js, PostgreSQL.

1. **Créer la base** PostgreSQL nommée `dbCabinet`. Les tables sont créées automatiquement au premier lancement (`ddl-auto=update`).
2. **Configurer l'accès** dans `Backend/src/main/resources/application.properties` : mets ton utilisateur et ton mot de passe PostgreSQL.
3. **Lancer le backend** :
   ```bash
   cd Backend
   ./mvnw spring-boot:run
   ```
 
4. **Lancer le frontend** :
   ```bash
   cd frontend
   npm install
   npm start
   ```


## Auteure

**Eya Benali**
