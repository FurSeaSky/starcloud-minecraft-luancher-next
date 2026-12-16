<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsMotion · 动效编排
 * 弹簧/缓动过渡。
 */
const props = withDefaults(defineProps<{
  preset?: 'fade' | 'scale' | 'slide' | 'spring'
  duration?: number
}>(), { preset: 'spring', duration: 400 })

const timing = computed(() => props.preset === 'spring' ? 'cubic-bezier(.34,1.56,.64,1)' : 'ease')
</script>

<template>
  <div class="ls-motion" :class="`ls-motion--${preset}`" :style="{ '--m-dur': `${duration}ms`, '--m-timing': timing }">
    <slot />
  </div>
</template>

<style scoped>
.ls-motion { transition: transform var(--m-dur, 400ms) var(--m-timing, ease), opacity var(--m-dur, 400ms) var(--m-timing, ease); }
.ls-motion--fade { }
.ls-motion--scale:hover { transform: scale(1.04); }
.ls-motion--slide:hover { transform: translateX(4px); }
.ls-motion--spring:hover { transform: scale(1.06); }
</style>