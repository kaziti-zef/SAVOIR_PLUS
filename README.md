# Savoir+

Plateforme de leçons vidéo pour les élèves du Cameroun, organisée par classe et par matière.

| Dossier | Contenu |
| --- | --- |
| `backend/` | API : Java 17, Spring Boot, Flyway |
| `frontend/` | Interface : Vue 3, Vite, CSS |
| `docs/` | Diagrammes et contrats d'API |
| `scripts/` | Création de la base vide |

## Installation (une seule fois)

Il faut Java 17 ou plus, Node.js 22 ou plus, et PostgreSQL 15 ou plus. Maven n'est pas nécessaire : `mvnw` s'en charge.

1. À la racine, copier `.env.example` en `.env`, puis choisir une valeur pour `DB_PASSWORD`.
2. Créer la base, avec la **même** valeur à la place de `VOTRE_MOT_DE_PASSE` :

   ```
   psql -U postgres -v mdp=VOTRE_MOT_DE_PASSE -f scripts/creer_base.sql
   ```

   Si la commande `psql` est introuvable sous Windows, elle se trouve dans `C:\Program Files\PostgreSQL\<version>\bin`.
   Avec Docker, remplacer cette étape par `docker compose up -d`.
3. Installer le front :

   ```
   cd frontend
   npm install
   ```

## Lancer le projet

Dans un premier terminal :

```
cd backend
.\mvnw spring-boot:run
```

Sous Linux ou macOS : `sh mvnw spring-boot:run`. Au démarrage, Flyway crée les tables et charge les données de test.

Dans un second terminal :

```
cd frontend
npm run dev
```

Ouvrir <http://localhost:5173> : la liste des matières doit s'afficher.

Pour lancer le backend depuis un éditeur, activer le profil `dev`. Sans lui, les données de test ne sont pas chargées.

## Comptes de test

Mot de passe commun : `Savoir2026!`

| Rôle | E-mail | Classe |
| --- | --- | --- |
| Superadministrateur | `superadmin@savoirplus.test` | |
| Administrateur | `admin@savoirplus.test` | |
| Enseignant | `enseignant@savoirplus.test` | |
| Élève | `eleve@savoirplus.test` | 6e |
| Élève | `technique@savoirplus.test` | 1ère année technique |
| Élève | `anglophone@savoirplus.test` | Upper Sixth |
| Élève désactivé (connexion refusée) | `desactive@savoirplus.test` | 6e |

Pour tester une route protégée dans Postman :

1. Envoyer `POST /api/auth/connexion` avec `{ "email": "eleve@savoirplus.test", "password": "Savoir2026!" }`.
2. Copier le `token` reçu dans l'autorisation **Bearer Token** des autres requêtes. Il est valable 2 heures.

Après 5 échecs de suite, un e-mail est bloqué 15 minutes. En local, `DELETE FROM tentative_connexion;` le débloque.
Sans `JWT_SECRET` dans `.env`, il faut se reconnecter après chaque redémarrage du backend.

## Base de données

- `backend/src/main/resources/db/migration/` crée les tables. **Ne jamais modifier un fichier déjà fusionné** : en ajouter un nouveau, nommé `VAAAAMMJJ_HHMM__description.sql`.
- `backend/src/main/resources/db/seed/R__donnees_test.sql` remplit les tables. Quand ce fichier change, le démarrage suivant **vide toutes les tables** et les remplit à nouveau. Les données saisies à la main en local sont alors perdues.

## Ajouter une fonctionnalité

Le module `taxonomie` contient un exemple complet, « Matière », à imiter :

- Back : `MatiereController`, `MatiereService`, `MatiereServiceImpl`, `MatiereRepository`, `Matiere`, `MatiereRequest`, `MatiereResponse`, `MatiereServiceImplTest`
- Front : `MatieresView.vue`, `CarteMatiere.vue`, `matiereApi.js`, `routes.js`

Les fichiers `.gitkeep` gardent les dossiers vides dans Git. Supprimer celui d'un dossier quand on y ajoute un premier fichier.

## Avant d'ouvrir une pull request

```
cd backend
.\mvnw test
```

```
cd frontend
npm run build
```
