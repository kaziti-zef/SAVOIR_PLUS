<script setup>
import { computed, onMounted, ref } from 'vue'
import { listerCommentaires } from '../api/commentaireApi'
import CarteCommentaire from './CarteCommentaire.vue'
import FormulaireCommentaire from './FormulaireCommentaire.vue'

const NIVEAU_MAX = 2 // 0 : commentaire, 1 : reponse, 2 : reponse a la reponse

const props = defineProps({ leconId: { type: Number, required: true } })

const commentaires = ref([])
const chargement = ref(true)
const erreur = ref('')

// Range chaque reponse sous son parent. Au-dela de NIVEAU_MAX, elle s'affiche a cote de son parent.
// La liste va du plus ancien au plus recent : un parent est toujours lu avant ses reponses.
const fils = computed(() => {
  const noeuds = new Map()
  const principaux = []
  for (const commentaire of commentaires.value) {
    const noeud = { commentaire, niveau: 0, dessus: null, reponses: [] }
    if (commentaire.parentId === null) {
      principaux.push(noeud)
    } else {
      const parent = noeuds.get(commentaire.parentId)
      if (!parent) continue // parent masque : ses reponses ne s'affichent pas
      noeud.dessus = parent.niveau === NIVEAU_MAX ? parent.dessus : parent
      noeud.niveau = noeud.dessus.niveau + 1
      noeud.dessus.reponses.push(noeud)
    }
    noeuds.set(commentaire.id, noeud)
  }
  return principaux
})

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
    <template v-else>
      <FormulaireCommentaire :lecon-id="leconId" @ajoute="commentaires.push($event)" />
      <p v-if="!fils.length">Aucun commentaire pour le moment.</p>
      <CarteCommentaire
        v-for="noeud in fils"
        :key="noeud.commentaire.id"
        :noeud="noeud"
        :lecon-id="leconId"
        @ajoute="commentaires.push($event)"
      />
    </template>
  </section>
</template>

<style scoped>
.commentaires {
  display: grid;
  gap: var(--espace-m);
}
.erreur {
  color: var(--couleur-danger);
}
</style>
