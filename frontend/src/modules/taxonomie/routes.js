export default [
  {
    path: 'matieres', // sans "/" au debut : la page s'affiche dans le cadre
    name: 'subjects',
    component: () => import('./views/MatieresView.vue'),
    meta: { layout: 'student' },
  },
]
