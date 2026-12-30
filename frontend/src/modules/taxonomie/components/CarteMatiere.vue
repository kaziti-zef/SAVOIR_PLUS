<script setup>
import BaseCarte from '@/commun/components/BaseCarte.vue'

defineProps({ matiere: { type: Object, required: true } })
</script>

<template>
  <BaseCarte>
    <h2 class="nom">{{ matiere.nom }}</h2>
    <p class="code">{{ matiere.code }}</p>
  </BaseCarte>
</template>

<style scoped>
.nom {
  font-size: 1.1rem;
}
.code {
  color: var(--couleur-texte-discret);
}
</style>
