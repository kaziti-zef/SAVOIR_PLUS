<script setup>
import BaseCarte from '@/commun/components/BaseCarte.vue'

defineProps({ subject: { type: Object, required: true } })
</script>

<template>
  <BaseCarte>
    <h2 class="name">{{ subject.name }}</h2>
    <p class="code">{{ subject.code }}</p>
  </BaseCarte>
</template>

<style scoped>
.name {
  font-size: 1.1rem;
}
.code {
  color: var(--color-text-muted);
}
</style>
