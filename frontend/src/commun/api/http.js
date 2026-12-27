import axios from 'axios'

// Le seul endroit qui connait l'adresse du backend.
const http = axios.create({
  baseURL: import.meta.env.VITE_API_URL ?? 'http://localhost:8080/api',
})

// Le back renvoie { message, champs }. On garantit ce format meme s'il ne repond pas.
http.interceptors.response.use(undefined, (erreur) =>
  Promise.reject({
    statut: erreur.response?.status,
    message: erreur.response?.data?.message ?? 'Le serveur ne répond pas. Réessayez dans un instant.',
    champs: erreur.response?.data?.champs ?? {},
  }),
)

export default http
