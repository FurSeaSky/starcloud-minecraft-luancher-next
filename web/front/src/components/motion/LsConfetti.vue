<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsConfetti · 撒花
 */
const props = withDefaults(defineProps<{
  active?: boolean
  pieces?: number
}>(), { active: false, pieces: 40 })

const items = computed(() => Array.from({ length: props.pieces }, (_, i) => i))
</script>

<template>
  <div v-if="active" class="ls-cf">
    <span
      v-for="i in items"
      :key="i"
      class="ls-cf__piece"
      :style="{ left: `${(i * 97) % 100}%`, animationDelay: `${(i % 10) * 0.06}s`, background: `hsl(${(i * 37) % 360}, 80%, 60%)` }"
    />
  </div>
</template>

<style scoped>
.ls-cf { position: fixed; inset: 0; z-index: 2600; pointer-events: none; overflow: hidden; }
.ls-cf__piece { position: absolute; top: -20px; width: 10px; height: 16px; border-radius: 2px; animation: ls-cf-fall 2.4s ease-in forwards; }
@keyframes ls-cf-fall { to { transform: translateY(110vh) rotate(720deg); opacity: .4; } }
</style>