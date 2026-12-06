<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsFocusTrap · 焦点锁定
 */
const props = withDefaults(defineProps<{
  active?: boolean
}>(), { active: true })

const root = ref<HTMLElement | null>(null)

function onKey(e: KeyboardEvent) {
  if (!props.active || e.key !== 'Tab' || !root.value) return
  const sel = 'button, [href], input, select, textarea, [tabindex]:not([tabindex="-1"])'
  const nodes = root.value.querySelectorAll<HTMLElement>(sel)
  if (!nodes.length) return
  const first = nodes[0]
  const last = nodes[nodes.length - 1]
  if (e.shiftKey && document.activeElement === first) { e.preventDefault(); last.focus() }
  else if (!e.shiftKey && document.activeElement === last) { e.preventDefault(); first.focus() }
}
</script>

<template>
  <div ref="root" class="ls-ft" @keydown="onKey"><slot /></div>
</template>

<style scoped>
.ls-ft { outline: none; }
</style>