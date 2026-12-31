<script setup>
import { computed, onMounted, reactive, ref, watch } from 'vue'
import BaseBouton from '@/commun/components/BaseBouton.vue'
import BaseChamp from '@/commun/components/BaseChamp.vue'
import { listClasses } from '@/modules/taxonomie/api/classeApi'
import { register } from '../api/authApi'
 
const form = reactive({
  lastName: '',
  firstName: '',
  email: '',
  phone: '',
  password: '',
  classId: null,
})
 
const classes = ref([])
const systemId = ref(null) // sert a filtrer les classes
const fields = ref({}) // les erreurs, champ par champ
const message = ref('') // l'erreur generale
const sending = ref(false)
const success = ref(false)
 
const systems = computed(() => {
  const byId = new Map()
  for (const c of classes.value) {
    byId.set(c.systemId, c.systemName)
  }
  return [...byId].map(([id, name]) => ({ id, name }))
})
 
const availableClasses = computed(() =>
  classes.value.filter((c) => c.systemId === systemId.value),
)
 
watch(systemId, () => {
  form.classId = null
})
 
onMounted(async () => {
  try {
    classes.value = await listClasses()
  } catch (e) {
    message.value = e.message
  }
})
 
async function submit() {
  fields.value = {}
  message.value = ''
  sending.value = true
  try {
    await register(form)
    success.value = true
  } catch (e) {
    fields.value = e.champs
    message.value = e.message
  } finally {
    sending.value = false
  }
}
</script>
 
<template>
  <main class="page">
    <h1>Créer un compte</h1>
 
    <p v-if="success" role="status">Your account has been created. You can log in now.</p>
 
    <form v-else class="form" novalidate @submit.prevent="submit">
      <p v-if="message" class="error" role="alert">{{ message }}</p>
 
      <BaseChamp v-model="form.lastName" libelle="nom" :erreur="fields.lastName" />
      <BaseChamp v-model="form.firstName" libelle="prenom" :erreur="fields.firstName" />
      <BaseChamp v-model="form.email" libelle="E-mail" type="email" :erreur="fields.email" />
      <BaseChamp v-model="form.phone" libelle="Téléphone" type="tel" :erreur="fields.phone" />
      <BaseChamp v-model="form.password" libelle="Mot de passe" type="password" :erreur="fields.password" />
 
      <div class="field">
        <label for="system">Système éducatif</label>
        <select id="system" v-model="systemId">
          <option :value="null" disabled>Choisir un système</option>
          <option v-for="s in systems" :key="s.id" :value="s.id">{{ s.name }}</option>
        </select>
      </div>
 
      <div class="field">
        <label for="class">Classe</label>
        <select
          id="class"
          v-model="form.classId"
          :disabled="!systemId"
          :aria-invalid="!!fields.classId"
        >
          <option :value="null" disabled>Choisir une class</option>
          <option v-for="c in availableClasses" :key="c.id" :value="c.id">{{ c.name }}</option>
        </select>
        <p v-if="fields.classId" class="error">{{ fields.classId }}</p>
      </div>
 
      <BaseBouton :disabled="sending">Créer mon compte</BaseBouton>
    </form>
  </main>
</template>
 
<style scoped>
.page {
  max-width: 480px;
  margin: 0 auto;
  padding: var(--espace-m);
}
.form {
  display: grid;
  gap: var(--espace-m);
  margin-top: var(--espace-m);
}
.field {
  display: grid;
  gap: 4px;
}
select {
  min-height: 44px;
  padding: var(--espace-s);
  border: 1px solid var(--couleur-bordure);
  border-radius: var(--rayon);
  font: inherit;
  color: inherit;
  background: var(--couleur-surface);
}
.error {
  color: var(--couleur-danger);
}
</style>
 
