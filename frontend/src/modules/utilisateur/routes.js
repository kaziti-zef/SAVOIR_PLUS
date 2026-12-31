// Les pages du module utilisateur. Exemple : voir modules/taxonomie/routes.js
export default [
  {
    path: '/inscription',
    name: 'register',
    component: () => import('./views/InscriptionView.vue'),
  },
]
