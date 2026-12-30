<script setup>
import { computed, onMounted, ref } from 'vue'
import { listerCommentaires } from '../api/commentaireApi'
import CarteCommentaire from './CarteCommentaire.vue'

const props = defineProps({ leconId: { type: Number, required: true } })

const commentaires = ref([])
const chargement = ref(true)
const erreur = ref('')

// Un seul niveau de reponse : chaque reponse est rangee sous son commentaire.
const fils = computed(() =>
  commentaires.value
    .filter((c) => c.parentId === null)
    .map((c) => ({ commentaire: c, reponses: commentaires.value.filter((r) => r.parentId === c.id) })),
)

// Le serveur a aussi supprime les reponses.
function retirer(id) {
  commentaires.value = commentaires.value.filter((c) => c.id !== id && c.parentId !== id)
}

onMounted(async () => {
  try {
    commentaires.value = await listerCommentaires(props.leconId)
  } catch (e) {
    erreur.value = e.message
  } finally {
    chargement.value = false
  }
})
</script>

<template>
  <section class="commentaires">
    <h2>Commentaires</h2>
    <p v-if="chargement">Chargement…</p>
    <p v-else-if="erreur" class="erreur" role="alert">{{ erreur }}</p>
    <p v-else-if="!fils.length">Aucun commentaire pour le moment.</p>
    <template v-else>
      <div v-for="fil in fils" :key="fil.commentaire.id" class="fil">
        <CarteCommentaire :commentaire="fil.commentaire" :lecon-id="leconId" @supprime="retirer" />
        <CarteCommentaire
          v-for="reponse in fil.reponses"
          :key="reponse.id"
          class="reponse"
          :commentaire="reponse"
          :lecon-id="leconId"
          @supprime="retirer"
        />
      </div>
    </template>
  </section>
</template>

<style scoped>
.commentaires,
.fil {
  display: grid;
  gap: var(--espace-m);
}
.reponse {
  margin-left: var(--espace-m);
}
.erreur {
  color: var(--couleur-danger);
}
</style>
