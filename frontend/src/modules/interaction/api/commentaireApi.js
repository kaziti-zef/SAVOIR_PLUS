import http from '@/commun/api/http'

export async function listerCommentaires(leconId) {
  const { data } = await http.get(`/lecons/${leconId}/commentaires`)
  return data
}

export async function ajouterCommentaire(leconId, { contenu, parentId }) {
  const { data } = await http.post(`/lecons/${leconId}/commentaires`, { contenu, parentId })
  return data
}
