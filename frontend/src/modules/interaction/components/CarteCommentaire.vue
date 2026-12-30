<script setup>
import { ref } from 'vue'
import BaseBouton from '@/commun/components/BaseBouton.vue'
import BaseCarte from '@/commun/components/BaseCarte.vue'
import FormulaireCommentaire from './FormulaireCommentaire.vue'

defineProps({
  // { commentaire, reponses } : voir ListeCommentaires.vue
  noeud: { type: Object, required: true },
  leconId: { type: Number, required: true },
})
const emit = defineEmits(['ajoute'])

const enReponse = ref(false)

function reponseAjoutee(commentaire) {
  enReponse.value = false
  emit('ajoute', commentaire)
}
</script>

<template>
  <div class="fil">
    <BaseCarte>
      <p class="auteur">{{ noeud.commentaire.auteur }}</p>
      <p class="date">{{ new Date(noeud.commentaire.dateCreation).toLocaleString('fr-FR') }}</p>
      <p class="contenu">{{ noeud.commentaire.contenu }}</p>
      <BaseBouton @click="enReponse = !enReponse">Répondre</BaseBouton>
      <FormulaireCommentaire
        v-if="enReponse"
        class="reponse"
        :lecon-id="leconId"
        :parent-id="noeud.commentaire.id"
        @ajoute="reponseAjoutee"
      />
    </BaseCarte>
    <div v-if="noeud.reponses.length" class="reponses">
      <CarteCommentaire
        v-for="reponse in noeud.reponses"
        :key="reponse.commentaire.id"
        :noeud="reponse"
        :lecon-id="leconId"
        @ajoute="emit('ajoute', $event)"
      />
    </div>
  </div>
</template>

<style scoped>
.fil,
.reponses {
  display: grid;
  gap: var(--espace-s);
}
.reponses {
  margin-left: var(--espace-m);
}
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
.reponse {
  margin-top: var(--espace-s);
}
</style>
