<script setup>
import { useId } from 'vue'

defineProps({
  libelle: { type: String, required: true },
  type: { type: String, default: 'text' },
  erreur: { type: String, default: '' },
})
const valeur = defineModel({ type: String })
const id = useId()
</script>

<template>
  <div class="champ">
    <label :for="id">{{ libelle }}</label>
    <input :id="id" v-model="valeur" :type="type" :aria-invalid="!!erreur" />
    <p v-if="erreur" class="erreur">{{ erreur }}</p>
  </div>
</template>

<style scoped>
.champ {
  display: grid;
  gap: 4px;
}
input {
  min-height: 44px;
  padding: var(--espace-s);
  border: 1px solid var(--couleur-bordure);
  border-radius: var(--rayon);
  font: inherit;
}
.erreur {
  color: var(--couleur-danger);
}
</style>
