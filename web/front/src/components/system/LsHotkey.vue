<script setup lang="ts">
import { computed, onMounted, onBeforeUnmount } from 'vue'

/**
 * LsHotkey · 快捷键绑定与展示
 */
const props = withDefaults(defineProps<{
  combo?: string
  prevent?: boolean
  disabled?: boolean
}>(), { combo: '', prevent: false, disabled: false })

const emit = defineEmits<{ (e: 'trigger'): void }>()

const keys = computed(() => props.combo ? props.combo.split('+') : [])

function match(e: KeyboardEvent): boolean {
  if (!props.combo) return false
  const parts = props.combo.toLowerCase().split('+')
  const key = e.key.toLowerCase()
  const hasCtrl = parts.includes('ctrl') || parts.includes('cmd') || parts.includes('meta')
  const hasShift = parts.includes('shift')
  const hasAlt = parts.includes('alt')
  if (hasCtrl !== (e.ctrlKey || e.metaKey)) return false
  if (hasShift !== e.shiftKey) return false
  if (hasAlt !== e.altKey) return false
  const main = parts.find(p => !['ctrl', 'cmd', 'meta', 'shift', 'alt'].includes(p))
  return main === key
}

function onKey(e: KeyboardEvent) {
  if (props.disabled) return
  if (match(e)) {
    if (props.prevent) e.preventDefault()
    emit('trigger')
  }
}
onMounted(() => window.addEventListener('keydown', onKey))
onBeforeUnmount(() => window.removeEventListener('keydown', onKey))
</script>

<template>
  <span class="ls-hotkey" style="display: contents">
    <slot :keys="keys" />
    <span v-if="keys.length" class="ls-hotkey__hint">
      <kbd v-for="(k, i) in keys" :key="i" class="ls-hotkey__kbd">{{ k }}</kbd>
    </span>
  </span>
</template>

<style scoped>
.ls-hotkey__hint { display: inline-flex; gap: 4px; margin-left: 6px; }
.ls-hotkey__kbd { padding: 2px 6px; font-family: inherit; font-size: 12px; color: var(--muted); background: var(--card); border: 1px solid var(--border); border-bottom-width: 2px; border-radius: 4px; }
</style>