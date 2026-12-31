import http from '@/commun/api/http'

// pour l'instant ce n'est que pour un eleve
export async function register(request) {
  const { data } = await http.post('/auth/inscription', request)
  return data
}
