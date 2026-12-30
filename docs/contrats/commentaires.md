# Contrat : lister et supprimer des commentaires

L'utilisateur est celui qui est connecté : le front n'envoie jamais son identifiant.

## `GET /api/lecons/{leconId}/commentaires`

Réponse 200, du plus ancien au plus récent, sans les commentaires masqués :

```json
[
  {
    "id": 1,
    "contenu": "Peut-on additionner trois fractions ?",
    "dateCreation": "2026-12-29T10:00:00",
    "auteur": "Awa Ndiaye",
    "parentId": null,
    "estAuteur": true
  }
]
```

- `parentId` : le commentaire auquel celui-ci répond, ou `null`.
- `estAuteur` : vrai si le commentaire appartient à l'utilisateur connecté. Le front affiche alors « Supprimer ».

## `DELETE /api/lecons/{leconId}/commentaires/{commentaireId}`

Réponse 204, sans contenu. Les réponses au commentaire sont supprimées avec lui.

## Erreurs

| Code | Cas |
| --- | --- |
| 401 | Non connecté |
| 403 | Suppression du commentaire d'un autre |
| 404 | Commentaire absent ou masqué ; pour la liste, leçon absente, en brouillon ou d'une autre classe |

## Utiliser la liste dans une page

```vue
<ListeCommentaires :key="lecon.id" :lecon-id="lecon.id" />
```

Le composant est dans `frontend/src/modules/interaction/components/`.
