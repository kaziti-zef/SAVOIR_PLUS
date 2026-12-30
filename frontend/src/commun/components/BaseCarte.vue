<template>
  <article class="card"><slot /></article>
</template>

<style scoped>
.card {
  padding: var(--space-m);
  border: 1px solid var(--color-border);
  border-radius: var(--radius);
  background: var(--color-surface);
}
</style>
