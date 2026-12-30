<script setup>
// Dans une page : <VideoPlayer :key="lesson.id" :lesson-id="lesson.id" :src="lesson.videoUrl" />
// La cle est necessaire : elle recree le lecteur quand on passe a une autre lecon.
import { onBeforeUnmount, onMounted, ref } from 'vue'
import BaseBouton from '@/commun/components/BaseBouton.vue'
import { getWatchProgress, saveWatchProgress } from '../api/watchProgressApi'

const SAVE_INTERVAL_SECONDS = 10

const props = defineProps({
  lessonId: { type: Number, required: true },
  src: { type: String, required: true },
})

const video = ref(null)
const loading = ref(true)
const resumePosition = ref(0) // 0 : rien a reprendre

let started = false // tant que l'eleve n'a rien lance, on ne remplace pas sa position
let lastSaved = { positionSeconds: 0, completed: false }

onMounted(async () => {
  document.addEventListener('visibilitychange', onVisibilityChange)
  try {
    resumePosition.value = (await getWatchProgress(props.lessonId)).positionSeconds
  } catch {
    // Sans position connue, la video demarre au debut.
  } finally {
    loading.value = false
  }
})

onBeforeUnmount(() => {
  document.removeEventListener('visibilitychange', onVisibilityChange)
  save()
  started = false // la video retiree de la page envoie encore des evenements
})

function playFrom(seconds) {
  resumePosition.value = 0
  video.value.currentTime = seconds
  video.value.play().catch(() => {}) // lecture bloquee par le navigateur : les commandes sont affichees
}

function onTimeUpdate() {
  if (!started) return
  const gap = Math.abs(video.value.currentTime - lastSaved.positionSeconds)
  if (gap >= SAVE_INTERVAL_SECONDS) save()
}

function onVisibilityChange() {
  if (document.visibilityState === 'hidden') save()
}

function save() {
  if (!started) return
  const current = {
    positionSeconds: Math.floor(video.value.currentTime),
    completed: video.value.ended,
  }
  if (
    current.positionSeconds === lastSaved.positionSeconds &&
    current.completed === lastSaved.completed
  ) {
    return
  }
  lastSaved = current
  // Un echec ne doit pas gener la lecture : la position suivante sera envoyee plus tard.
  saveWatchProgress(props.lessonId, current).catch(() => {})
}
</script>

<template>
  <div class="player">
    <video
      ref="video"
      class="video"
      :src="src"
      :controls="!loading && !resumePosition"
      preload="metadata"
      playsinline
      @play="started = true"
      @timeupdate="onTimeUpdate"
      @pause="save"
      @ended="save"
    />
    <div v-if="resumePosition" class="choice" role="group" aria-label="Reprendre la vidéo">
      <BaseBouton @click="playFrom(resumePosition)">
        Reprendre à {{ Math.floor(resumePosition / 60) }}:{{
          String(resumePosition % 60).padStart(2, '0')
        }}
      </BaseBouton>
      <BaseBouton class="restart" @click="playFrom(0)">Recommencer</BaseBouton>
    </div>
  </div>
</template>

<style scoped>
.player {
  position: relative;
  overflow: hidden;
  border-radius: var(--rayon);
  background: var(--couleur-texte);
}
.video {
  display: block;
  width: 100%;
  aspect-ratio: 16 / 9;
}
.choice {
  position: absolute;
  inset: 0;
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  align-content: center;
  justify-content: center;
  gap: var(--espace-m);
  padding: var(--espace-m);
  background: color-mix(in srgb, var(--couleur-texte) 70%, transparent);
}
.choice .restart {
  color: var(--couleur-texte);
  background: var(--couleur-surface);
}
</style>
