// Les pages du module utilisateur. Exemple : voir modules/taxonomie/routes.js
export default [
  {
    path: '/inscription',
    name: 'inscription',
    component: () => import('./views/InscriptionView.vue'),
  },
]
