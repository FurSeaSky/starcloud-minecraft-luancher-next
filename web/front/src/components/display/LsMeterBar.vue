<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsMeterBar · 分段进度条
 * 评分分布。
 */
export interface LsMeterSegment { value: number; color?: string }

const props = withDefaults(defineProps<{
  segments?: LsMeterSegment[]
  height?: number
}>(), { segments: () => [], height: 10 })

const total = computed(() => props.segments.reduce((s, x) => s + x.value, 0))
function pct(v: number) { return total.value ? (v / total.value) * 100 : 0 }
</script>

<template>
  <div class="ls-mb" :style="{ height: `${height}px` }">
    <div
      v-for="(s, i) in segments"
      :key="i"
      class="ls-mb__seg"
      :style="{ width: `${pct(s.value)}%`, background: s.color || 'var(--side, var(--core))' }"
    />
  </div>
</template>

<style scoped>
.ls-mb { display: flex; width: 100%; border-radius: 999px; overflow: hidden; background: var(--bg-deep); border: 1px solid var(--border); }
.ls-mb__seg { height: 100%; }
</style>