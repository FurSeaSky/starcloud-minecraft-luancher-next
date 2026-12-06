<script setup lang="ts">
/**
 * LsMarquee · 跑马灯
 * 横向无缝滚动。
 */
withDefaults(defineProps<{
  speed?: number
  pauseOnHover?: boolean
}>(), { speed: 30, pauseOnHover: true })
</script>

<template>
  <div class="ls-mq" :class="{ 'ls-mq--pause': pauseOnHover }">
    <div class="ls-mq__track" :style="{ animationDuration: `${speed}s` }">
      <div class="ls-mq__group"><slot /></div>
      <div class="ls-mq__group" aria-hidden="true"><slot /></div>
    </div>
  </div>
</template>

<style scoped>
.ls-mq { overflow: hidden; }
.ls-mq__track { display: flex; width: max-content; animation: ls-mq-scroll 30s linear infinite; }
.ls-mq__group { display: flex; flex: none; }
.ls-mq--pause:hover .ls-mq__track { animation-play-state: paused; }
@keyframes ls-mq-scroll { to { transform: translateX(-50%); } }
</style>