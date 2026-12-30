import { createRouter, createWebHistory } from 'vue-router'
import LayoutAdmin from '@/commun/layouts/LayoutAdmin.vue'
import LayoutEleve from '@/commun/layouts/LayoutEleve.vue'
import abonnement from '@/modules/abonnement/routes'
import interaction from '@/modules/interaction/routes'
import lecon from '@/modules/lecon/routes'
import taxonomie from '@/modules/taxonomie/routes'
import utilisateur from '@/modules/utilisateur/routes'
import visionnage from '@/modules/visionnage/routes'

// On n'ajoute pas de page ici : chaque module declare les siennes dans son routes.js.
// meta.cadre choisit le cadre autour de la page : 'eleve', 'admin', ou rien (connexion, inscription).
const pages = [...utilisateur, ...taxonomie, ...lecon, ...interaction, ...visionnage, ...abonnement]
const avecCadre = (cadre) => pages.filter((page) => page.meta?.cadre === cadre)

export default createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', redirect: '/matieres' }, // provisoire, en attendant la page d'accueil
    { path: '/', component: LayoutEleve, children: avecCadre('eleve') },
    { path: '/admin', component: LayoutAdmin, children: avecCadre('admin') },
    ...avecCadre(undefined),
  ],
})
