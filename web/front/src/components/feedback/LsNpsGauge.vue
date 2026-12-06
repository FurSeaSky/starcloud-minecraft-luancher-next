<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsNpsGauge · NPS 仪表
 * 0-10 推荐度刻度。
 */
const props = withDefaults(defineProps<{
  value?: number
}>(), { value: 0 })

const segment = computed(() => {
  const v = Math.min(10, Math.max(0, props.value))
  if (v <= 6) return 'detractor'
  if (v <= 8) return 'passive'
  return 'promoter'
})
</script>

<template>
  <div class="ls-ng">
    <div class="ls-ng__scale">
      <span
        v-for="n in 11"
        :key="n - 1"
        class="ls-ng__cell"
        :class="{ 'ls-ng__cell--active': n - 1 <= value }"
      >{{ n - 1 }}</span>
    </div>
    <div class="ls-ng__bar">
      <span class="ls-ng__marker" :style="{ left: `${(Math.min(10, Math.max(0, value)) / 10) * 100}%` }" />
    </div>
    <span class="ls-ng__label" :class="`ls-ng__label--${segment}`">{{ segment === 'promoter' ? '推荐者' : segment === 'passive' ? '被动者' : '贬损者' }}</span>
  </div>
</template>

<style scoped>
.ls-ng { display: flex; flex-direction: column; gap: 10px; }
.ls-ng__scale { display: flex; justify-content: space-between; }
.ls-ng__cell { font-size: 12px; color: var(--muted); font-variant-numeric: tabular-nums; }
.ls-ng__cell--active { color: var(--heading); font-weight: 700; }
.ls-ng__bar { position: relative; height: 6px; border-radius: 3px; background: var(--bg-deep); }
.ls-ng__marker { position: absolute; top: 50%; width: 14px; height: 14px; border-radius: 50%; background: var(--side, var(--core)); transform: translate(-50%, -50%); border: 2px solid var(--card); }
.ls-ng__label { font-size: 12.5px; font-weight: 600; }
.ls-ng__label--promoter { color: #16a34a; }
.ls-ng__label--passive { color: #d97706; }
.ls-ng__label--detractor { color: #dc2626; }
</style>