<template>
  <button class="button"><slot /></button>
</template>

<style scoped>
.button {
  min-height: 44px;
  padding: var(--space-s) var(--space-m);
  border: 0;
  border-radius: var(--radius);
  font: inherit;
  font-weight: 600;
  color: var(--color-on-primary);
  background: var(--color-primary);
  cursor: pointer;
}
.button:disabled {
  opacity: 0.6;
  cursor: default;
}
</style>
