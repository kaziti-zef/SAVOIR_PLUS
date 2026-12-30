# Contrat : reprendre une vidéo

Réservé au rôle `ELEVE`. L'élève est celui qui est connecté : le front n'envoie jamais son identifiant.

## `GET /api/lecons/{lessonId}/visionnage`

Réponse 200 :

```json
{ "positionSeconds": 42, "completed": false }
```

`positionSeconds` vaut 0 s'il n'y a rien à reprendre : vidéo jamais commencée, ou arrivée à la fin.

## `PUT /api/lecons/{lessonId}/visionnage`

Corps envoyé, les deux champs sont obligatoires :

```json
{ "positionSeconds": 42, "completed": false }
```

Réponse 204, sans contenu. Une leçon terminée le reste si l'élève la regarde à nouveau.

## Erreurs

| Code | Cas |
| --- | --- |
| 400 | Position absente ou négative, `completed` absent |
| 401 | Non connecté |
| 403 | Connecté avec un autre rôle qu'élève |
| 404 | Leçon absente, en brouillon ou d'une autre classe |

## Utiliser le lecteur dans une page

```vue
<VideoPlayer :key="lesson.id" :lesson-id="lesson.id" :src="lesson.videoUrl" />
```

Le composant est dans `frontend/src/modules/visionnage/components/`. Il propose de reprendre et enregistre la position tout seul : toutes les 10 secondes, à la pause, à la fin et quand l'élève quitte la page.
