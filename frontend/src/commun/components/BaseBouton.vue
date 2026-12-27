<template>
  <button class="bouton"><slot /></button>
</template>

<style scoped>
.bouton {
  min-height: 44px;
  padding: var(--espace-s) var(--espace-m);
  border: 0;
  border-radius: var(--rayon);
  font: inherit;
  font-weight: 600;
  color: var(--couleur-sur-primaire);
  background: var(--couleur-primaire);
  cursor: pointer;
}
.bouton:disabled {
  opacity: 0.6;
  cursor: default;
}
</style>
