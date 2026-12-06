<script setup lang="ts">
/**
 * LsVideo · 视频播放器
 * 内容、教程。
 */
withDefaults(defineProps<{
  src: string
  poster?: string
  controls?: boolean
  autoplay?: boolean
  ratio?: string
}>(), { poster: '', controls: true, autoplay: false, ratio: '16 / 9' })
</script>

<template>
  <div class="ls-video" :style="{ aspectRatio: ratio }">
    <video
      class="ls-video__el"
      :src="src"
      :poster="poster || undefined"
      :controls="controls"
      :autoplay="autoplay"
      playsinline
    />
  </div>
</template>

<style scoped>
.ls-video { width: 100%; overflow: hidden; border-radius: 4px; background: #000; }
.ls-video__el { width: 100%; height: 100%; display: block; object-fit: contain; }
</style>