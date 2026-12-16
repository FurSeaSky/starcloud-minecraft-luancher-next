<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsBadgeCount · 计数徽标
 * 未读数。
 */
const props = withDefaults(defineProps<{
  count: number
  max?: number
  showZero?: boolean
  tone?: 'default' | 'error' | 'success' | 'warning'
}>(), { max: 99, showZero: false, tone: 'default' })

const text = computed(() => {
  if (props.count <= 0) return '0'
  return props.count > props.max ? `${props.max}+` : String(props.count)
})
const visible = computed(() => props.showZero || props.count > 0)
</script>

<template>
  <span v-if="visible" class="ls-bc" :class="`ls-bc--${tone}`">{{ text }}</span>
</template>

<style scoped>
.ls-bc {
  display: inline-flex; align-items: center; justify-content: center;
  min-width: 18px; height: 18px; padding: 0 5px; box-sizing: border-box;
  font-size: 11px; font-weight: 700; line-height: 1; border-radius: 999px;
  font-variant-numeric: tabular-nums;
}
.ls-bc--default { background: var(--side, var(--core)); color: var(--on-side); }
.ls-bc--error { background: #ef4444; color: #fff; }
.ls-bc--success { background: #22c55e; color: #fff; }
.ls-bc--warning { background: #f59e0b; color: #fff; }
</style>