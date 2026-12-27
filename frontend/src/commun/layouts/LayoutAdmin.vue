<template>
  <header class="entete">
    <RouterLink class="marque" to="/">Savoir+ administration</RouterLink>
    <nav>
      <!-- Les liens des pages admin viendront ici -->
    </nav>
  </header>
  <main class="contenu">
    <RouterView />
  </main>
</template>

<style scoped>
.entete {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: var(--espace-m);
  padding: var(--espace-m);
  background: var(--couleur-surface);
  border-bottom: 1px solid var(--couleur-bordure);
}
.marque {
  font-size: 1.25rem;
  font-weight: 700;
  text-decoration: none;
}
.contenu {
  max-width: 1100px;
  margin: 0 auto;
  padding: var(--espace-m);
}
</style>
