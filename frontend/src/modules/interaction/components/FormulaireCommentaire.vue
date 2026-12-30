<script setup>
import { ref } from 'vue'
import BaseBouton from '@/commun/components/BaseBouton.vue'
import BaseChamp from '@/commun/components/BaseChamp.vue'
import { ajouterCommentaire } from '../api/commentaireApi'

const props = defineProps({
  leconId: { type: Number, required: true },
  parentId: { type: Number, default: null }, // rempli seulement pour une reponse
})
const emit = defineEmits(['ajoute'])

const contenu = ref('')
const erreur = ref('')
const envoi = ref(false)

async function envoyer() {
  erreur.value = ''
  envoi.value = true
  try {
    const commentaire = await ajouterCommentaire(props.leconId, {
      contenu: contenu.value,
      parentId: props.parentId,
    })
    contenu.value = ''
    emit('ajoute', commentaire)
  } catch (e) {
    erreur.value = e.champs.contenu ?? e.message
  } finally {
    envoi.value = false
  }
}
</script>

<template>
  <form class="formulaire" @submit.prevent="envoyer">
    <BaseChamp
      v-model="contenu"
      :libelle="parentId ? 'Votre réponse' : 'Votre commentaire'"
      :erreur="erreur"
    />
    <BaseBouton class="envoyer" :disabled="envoi">Envoyer</BaseBouton>
  </form>
</template>

<style scoped>
.formulaire {
  display: grid;
  gap: var(--espace-s);
}
.envoyer {
  justify-self: start;
}
</style>
