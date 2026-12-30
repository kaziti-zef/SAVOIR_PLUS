import { createRouter, createWebHistory } from 'vue-router'
import LayoutAdmin from '@/commun/layouts/LayoutAdmin.vue'
import LayoutEleve from '@/commun/layouts/LayoutEleve.vue'
import subscription from '@/modules/abonnement/routes'
import interaction from '@/modules/interaction/routes'
import lesson from '@/modules/lecon/routes'
import taxonomy from '@/modules/taxonomie/routes'
import user from '@/modules/utilisateur/routes'
import viewing from '@/modules/visionnage/routes'

// On n'ajoute pas de page ici : chaque module declare les siennes dans son routes.js.
// meta.layout choisit le cadre autour de la page : 'student', 'admin', ou rien (connexion, inscription).
const pages = [...user, ...taxonomy, ...lesson, ...interaction, ...viewing, ...subscription]
const withLayout = (layout) => pages.filter((page) => page.meta?.layout === layout)

export default createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', redirect: '/matieres' }, // provisoire, en attendant la page d'accueil
    { path: '/', component: LayoutEleve, children: withLayout('student') },
    { path: '/admin', component: LayoutAdmin, children: withLayout('admin') },
    ...withLayout(undefined),
  ],
})
