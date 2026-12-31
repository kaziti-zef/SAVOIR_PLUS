import http from '@/commun/api/http'

export async function listClasses() {//lister les classes
  const { data } = await http.get('/classes')
  return data
}
