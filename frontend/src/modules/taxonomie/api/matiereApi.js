import http from '@/commun/api/http'

// Tant qu'un endpoint n'existe pas, renvoyer ici de fausses donnees au meme format :
// return [{ id: 1, name: 'Mathématiques', code: 'MATH', systemId: 1 }]
export async function listSubjects(systemId) {
  const { data } = await http.get('/matieres', { params: { systemId } })
  return data
}
