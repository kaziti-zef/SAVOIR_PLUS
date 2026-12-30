<script setup>
import { onMounted, ref } from 'vue'
import { listSubjects } from '../api/matiereApi'
import CarteMatiere from '../components/CarteMatiere.vue'

const subjects = ref([])
const loading = ref(true)
const error = ref('')

onMounted(async () => {
  try {
    subjects.value = await listSubjects()
  } catch (e) {
    error.value = e.message
  } finally {
    loading.value = false
  }
})
</script>

<template>
  <h1>Matières</h1>
  <p v-if="loading">Loading…</p>
  <p v-else-if="error" class="error" role="alert">{{ error }}</p>
  <p v-else-if="!subjects.length">No subjects yet.</p>
  <div v-else class="grid">
    <CarteMatiere v-for="subject in subjects" :key="subject.id" :subject="subject" />
  </div>
</template>

<style scoped>
.grid {
  display: grid;
  gap: var(--space-m);
  margin-top: var(--space-m);
}
.error {
  color: var(--color-danger);
}
@media (min-width: 768px) {
  .grid {
    grid-template-columns: repeat(3, 1fr);
  }
}
</style>
