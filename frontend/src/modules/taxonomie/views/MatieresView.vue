<script setup>
import { onMounted, ref } from 'vue'
import { listerMatieres } from '../api/matiereApi'
import CarteMatiere from '../components/CarteMatiere.vue'

const matieres = ref([])
const chargement = ref(true)
const erreur = ref('')

onMounted(async () => {
  try {
    matieres.value = await listerMatieres()
  } catch (e) {
    erreur.value = e.message
  } finally {
    chargement.value = false
  }
})
</script>

<template>
  <h1>Matières</h1>
  <p v-if="chargement">Chargement…</p>
  <p v-else-if="erreur" class="erreur" role="alert">{{ erreur }}</p>
  <p v-else-if="!matieres.length">Aucune matière pour le moment.</p>
  <div v-else class="grille">
    <CarteMatiere v-for="matiere in matieres" :key="matiere.id" :matiere="matiere" />
  </div>
</template>

<style scoped>
.grille {
  display: grid;
  gap: var(--espace-m);
  margin-top: var(--espace-m);
}
.erreur {
  color: var(--couleur-danger);
}
@media (min-width: 768px) {
  .grille {
    grid-template-columns: repeat(3, 1fr);
  }
}
</style>
