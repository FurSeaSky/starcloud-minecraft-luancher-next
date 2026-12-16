<script setup lang="ts">
/**
 * LsAudio · 音频播放器
 * 播客、语音。
 */
withDefaults(defineProps<{
  src: string
  title?: string
  controls?: boolean
}>(), { title: '', controls: true })
</script>

<template>
  <div class="ls-audio">
    <span v-if="title" class="ls-audio__title">{{ title }}</span>
    <audio class="ls-audio__el" :src="src" :controls="controls" />
  </div>
</template>

<style scoped>
.ls-audio {
  display: flex; align-items: center; gap: 12px; padding: 10px 12px;
  background: var(--card); border: 1px solid var(--border); border-radius: 4px;
}
.ls-audio__title { font-size: 13px; font-weight: 600; color: var(--heading); }
.ls-audio__el { flex: 1; min-width: 0; height: 36px; }
</style>