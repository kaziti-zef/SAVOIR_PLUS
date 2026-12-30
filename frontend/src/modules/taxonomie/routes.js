export default [
  {
    path: 'matieres', // sans "/" au debut : la page s'affiche dans le cadre
    name: 'matieres',
    component: () => import('./views/MatieresView.vue'),
    meta: { cadre: 'eleve' },
  },
]
