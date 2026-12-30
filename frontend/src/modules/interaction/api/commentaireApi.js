import http from '@/commun/api/http'

export async function listerCommentaires(leconId) {
  const { data } = await http.get(`/lecons/${leconId}/commentaires`)
  return data
}

export async function supprimerCommentaire(leconId, commentaireId) {
  await http.delete(`/lecons/${leconId}/commentaires/${commentaireId}`)
}
