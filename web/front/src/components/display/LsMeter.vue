<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsMeter · 刻度表/等级条
 * 强度、等级展示。
 */
const props = withDefaults(defineProps<{
  value: number
  min?: number
  max?: number
  label?: string
}>(), { min: 0, max: 100, label: '' })

const pct = computed(() => Math.max(0, Math.min(100, ((props.value - props.min) / (props.max - props.min)) * 100)))
</script>

<template>
  <div class="ls-meter">
    <div v-if="label" class="ls-meter__label">{{ label }}</div>
    <div class="ls-meter__track">
      <div class="ls-meter__fill" :style="{ width: `${pct}%` }" />
    </div>
  </div>
</template>

<style scoped>
.ls-meter__label { font-size: 12px; font-weight: 600; color: var(--muted); margin-bottom: 4px; }
.ls-meter__track { height: 8px; border-radius: 999px; background: var(--bg-deep); border: 1px solid var(--border); overflow: hidden; }
.ls-meter__fill { height: 100%; border-radius: 999px; background: var(--side, var(--core)); transition: width .3s ease; }
</style>