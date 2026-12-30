<script setup>
import { useId } from 'vue'

defineProps({
  label: { type: String, required: true },
  type: { type: String, default: 'text' },
  error: { type: String, default: '' },
})
const value = defineModel({ type: String })
const id = useId()
</script>

<template>
  <div class="field">
    <label :for="id">{{ label }}</label>
    <input :id="id" v-model="value" :type="type" :aria-invalid="!!error" />
    <p v-if="error" class="error">{{ error }}</p>
  </div>
</template>

<style scoped>
.field {
  display: grid;
  gap: 4px;
}
input {
  min-height: 44px;
  padding: var(--space-s);
  border: 1px solid var(--color-border);
  border-radius: var(--radius);
  font: inherit;
}
.error {
  color: var(--color-danger);
}
</style>
