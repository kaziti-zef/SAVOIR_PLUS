<template>
  <article class="carte"><slot /></article>
</template>

<style scoped>
.carte {
  padding: var(--espace-m);
  border: 1px solid var(--couleur-bordure);
  border-radius: var(--rayon);
  background: var(--couleur-surface);
}
</style>
