<template>
  <header class="header">
    <RouterLink class="brand" to="/">Savoir+ administration</RouterLink>
    <nav>
      <!-- Les liens des pages admin viendront ici -->
    </nav>
  </header>
  <main class="content">
    <RouterView />
  </main>
</template>

<style scoped>
.header {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: var(--space-m);
  padding: var(--space-m);
  background: var(--color-surface);
  border-bottom: 1px solid var(--color-border);
}
.brand {
  font-size: 1.25rem;
  font-weight: 700;
  text-decoration: none;
}
.content {
  max-width: 1100px;
  margin: 0 auto;
  padding: var(--space-m);
}
</style>
