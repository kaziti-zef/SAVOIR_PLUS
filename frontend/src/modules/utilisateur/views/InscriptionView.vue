<script setup>
import { computed, onMounted, reactive, ref, watch } from 'vue'
import BaseBouton from '@/commun/components/BaseBouton.vue'
import BaseChamp from '@/commun/components/BaseChamp.vue'
import { listClasses } from '@/modules/taxonomie/api/classeApi'
import { register } from '../api/authApi'
 
const formulaire = reactive({
  nom: '',
  prenom: '',
  email: '',
  telephone: '',
  motDePasse: '',
  classeId: null,
})
 
const classes = ref([])
const systemeId = ref(null) // sert a filtrer les classes
const champs = ref({}) // les erreurs, champ par champ
const message = ref('') // l'erreur generale
const envoi = ref(false)
const reussi = ref(false)
 
const systemes = computed(() => {
  const parId = new Map()
  for (const c of classes.value) {
    parId.set(c.systemeId, c.systemeNom)
  }
  return [...parId].map(([id, nom]) => ({ id, nom }))
})
 
const classesProposees = computed(() =>
  classes.value.filter((c) => c.systemeId === systemeId.value),
)
 
watch(systemeId, () => {
  formulaire.classeId = null
})
 
onMounted(async () => {
  try {
    classes.value = await listClasses()
  } catch (e) {
    message.value = e.message
  }
})
 
async function submit() {
  champs.value = {}
  message.value = ''
  envoi.value = true
  try {
    await register(formulaire)
    reussi.value = true
  } catch (e) {
    champs.value = e.champs
    message.value = e.message
  } finally {
    envoi.value = false
  }
}
</script>
 
<template>
  <main class="page">
    <h1>Créer un compte</h1>
 
    <p v-if="reussi" role="status">Votre compte est créé. Vous pouvez vous connecter.</p>
 
    <form v-else class="formulaire" novalidate @submit.prevent="submit">
      <p v-if="message" class="erreur" role="alert">{{ message }}</p>
 
      <BaseChamp v-model="formulaire.nom" libelle="Nom" :erreur="champs.nom" />
      <BaseChamp v-model="formulaire.prenom" libelle="Prénom" :erreur="champs.prenom" />
      <BaseChamp v-model="formulaire.email" libelle="E-mail" type="email" :erreur="champs.email" />
      <BaseChamp
        v-model="formulaire.telephone"
        libelle="Téléphone"
        type="tel"
        :erreur="champs.telephone"
      />
      <BaseChamp
        v-model="formulaire.motDePasse"
        libelle="Mot de passe"
        type="password"
        :erreur="champs.motDePasse"
      />
 
      <div class="champ">
        <label for="systeme">Système éducatif</label>
        <select id="systeme" v-model="systemeId">
          <option :value="null" disabled>Choisir un système</option>
          <option v-for="s in systemes" :key="s.id" :value="s.id">{{ s.nom }}</option>
        </select>
      </div>
 
      <div class="champ">
        <label for="classe">Classe</label>
        <select
          id="classe"
          v-model="formulaire.classeId"
          :disabled="!systemeId"
          :aria-invalid="!!champs.classeId"
        >
          <option :value="null" disabled>Choisir une classe</option>
          <option v-for="c in classesProposees" :key="c.id" :value="c.id">{{ c.nom }}</option>
        </select>
        <p v-if="champs.classeId" class="erreur">{{ champs.classeId }}</p>
      </div>
 
      <BaseBouton :disabled="envoi">Créer mon compte</BaseBouton>
    </form>
  </main>
</template>
 
<style scoped>
.page {
  max-width: 480px;
  margin: 0 auto;
  padding: var(--espace-m);
}
.formulaire {
  display: grid;
  gap: var(--espace-m);
  margin-top: var(--espace-m);
}
.champ {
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
.erreur {
  color: var(--couleur-danger);
}
</style>
 
