<script setup>
import { ref } from 'vue'
import BaseBouton from '@/commun/components/BaseBouton.vue'
import BaseCarte from '@/commun/components/BaseCarte.vue'
import { supprimerCommentaire } from '../api/commentaireApi'

const props = defineProps({
  commentaire: { type: Object, required: true },
  leconId: { type: Number, required: true },
})
const emit = defineEmits(['supprime'])

const confirmation = ref(false)
const suppression = ref(false)
const erreur = ref('')

function demanderConfirmation() {
  erreur.value = ''
  confirmation.value = true
}

async function supprimer() {
  suppression.value = true
  try {
    await supprimerCommentaire(props.leconId, props.commentaire.id)
    emit('supprime', props.commentaire.id)
  } catch (e) {
    erreur.value = `Le commentaire n'a pas été supprimé. ${e.message}`
    confirmation.value = false
  } finally {
    suppression.value = false
  }
}
</script>

<template>
  <BaseCarte>
    <p class="auteur">{{ commentaire.auteur }}</p>
    <p class="date">{{ new Date(commentaire.dateCreation).toLocaleString('fr-FR') }}</p>
    <p class="contenu">{{ commentaire.contenu }}</p>

    <template v-if="commentaire.estAuteur">
      <div v-if="confirmation" role="group" aria-label="Confirmer la suppression">
        <!-- Toujours prevenir : une reponse a pu arriver depuis le chargement de la page. -->
        <p v-if="commentaire.parentId === null">
          Supprimer ce commentaire ? S'il a reçu des réponses, elles seront supprimées avec lui.
        </p>
        <p v-else>Supprimer cette réponse ?</p>
        <div class="actions">
          <BaseBouton :disabled="suppression" @click="confirmation = false">Annuler</BaseBouton>
          <BaseBouton class="danger" :disabled="suppression" @click="supprimer">
            Confirmer la suppression
          </BaseBouton>
        </div>
      </div>
      <div v-else class="actions">
        <BaseBouton class="danger" @click="demanderConfirmation">Supprimer</BaseBouton>
      </div>
    </template>
    <p v-if="erreur" class="erreur" role="alert">{{ erreur }}</p>
  </BaseCarte>
</template>

<style scoped>
.auteur {
  font-weight: 600;
}
.date {
  font-size: 0.875rem;
  color: var(--couleur-texte-discret);
}
.contenu {
  margin: var(--espace-s) 0;
  overflow-wrap: anywhere;
}
.actions {
  display: flex;
  flex-wrap: wrap;
  gap: var(--espace-s);
  margin-top: var(--espace-s);
}
.actions .danger {
  background: var(--couleur-danger);
}
.erreur {
  margin-top: var(--espace-s);
  color: var(--couleur-danger);
}
</style>
