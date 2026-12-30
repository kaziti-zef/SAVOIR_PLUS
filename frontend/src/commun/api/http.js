import axios from 'axios'

// Le seul endroit qui connait l'adresse du backend.
const http = axios.create({
  baseURL: import.meta.env.VITE_API_URL ?? 'http://localhost:8080/api',
})

// Le back renvoie { message, fields }. On garantit ce format meme s'il ne repond pas.
http.interceptors.response.use(undefined, (error) =>
  Promise.reject({
    status: error.response?.status,
    message: error.response?.data?.message ?? 'The server is not responding. Please try again in a moment.',
    fields: error.response?.data?.fields ?? {},
  }),
)

export default http
