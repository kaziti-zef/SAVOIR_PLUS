import http from '@/commun/api/http'

// Tant qu'un endpoint n'existe pas, renvoyer ici de fausses donnees au meme format :
// return [{ id: 1, nom: 'Mathématiques', code: 'MATH', systemeId: 1 }]
export async function listerMatieres(systemeId) {
  const { data } = await http.get('/matieres', { params: { systemeId } })
  return data
}
