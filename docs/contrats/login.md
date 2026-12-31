# Contrat : se connecter

Une seule route pour tous les rôles. Elle est ouverte à tous.

## `POST /api/auth/connexion`

Corps envoyé, les deux champs sont obligatoires :

```json
{ "email": "eleve@savoirplus.test", "password": "..." }
```

Les majuscules et les espaces autour de l'e-mail sont ignorés.

Réponse 200 :

```json
{
  "token": "eyJ...",
  "expiresAt": "2026-12-31T16:00:00Z",
  "user": { "id": 2, "lastName": "Ndiaye", "firstName": "Awa", "role": "ELEVE" }
}
```

`role` vaut `ELEVE`, `ENSEIGNANT`, `ADMIN` ou `SUPER_ADMIN`. `expiresAt` est en heure UTC.

## Erreurs de cette route

Le corps est toujours `{ "message": "...", "champs": { } }`.

| Code | Cas |
| --- | --- |
| 400 | Un champ est vide ou trop long : le détail est dans `champs` |
| 401 | E-mail ou mot de passe faux, avec le même message dans les deux cas |
| 403 | Mot de passe correct, mais compte désactivé |
| 429 | Trop d'échecs : après 5 échecs de suite, l'e-mail est bloqué 15 minutes, même avec le bon mot de passe |

Le cinquième échec répond encore 401. C'est la tentative suivante qui répond 429.

## Utiliser le jeton

Sur toutes les routes protégées, envoyer l'en-tête :

```
Authorization: Bearer eyJ...
```

| Code | Cas |
| --- | --- |
| 401 | Jeton absent, faux ou expiré : il faut se reconnecter |
| 403 | Connecté, mais le rôle n'a pas accès à cette route |

Un jeton faux ou expiré est refusé même sur une route ouverte à tous. Ne pas envoyer d'ancien jeton à `/api/auth/connexion`.

Dans le back, `Principal.getName()` donne l'e-mail de l'utilisateur connecté.
