import http from '@/commun/api/http'

// pour l'instant ce n'est que pour un eleve
export async function register(demande) {
  const { data } = await http.post('/auth/inscription', demande)
  return data
}
