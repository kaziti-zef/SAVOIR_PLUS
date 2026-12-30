import http from '@/commun/api/http'

// { positionSeconds, completed } : positionSeconds vaut 0 s'il n'y a rien a reprendre.
export async function getWatchProgress(lessonId) {
  // La video attend cette reponse : au-dela de 5 secondes, on la laisse demarrer sans.
  const { data } = await http.get(`/lecons/${lessonId}/visionnage`, { timeout: 5000 })
  return data
}

export async function saveWatchProgress(lessonId, { positionSeconds, completed }) {
  await http.put(
    `/lecons/${lessonId}/visionnage`,
    { positionSeconds, completed },
    // keepalive : la requete aboutit meme si l'eleve ferme la page.
    { adapter: 'fetch', fetchOptions: { keepalive: true } },
  )
}
