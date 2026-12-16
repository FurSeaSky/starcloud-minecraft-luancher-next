<script lang="ts">
/**
 * LsCommand · 命令注册
 */
export interface LsCommandDef {
  id: string
  label: string
  shortcut?: string
  run: () => void
}

export const lsCommandRegistry = new Map<string, LsCommandDef>()
</script>

<script setup lang="ts">
import { onMounted, onBeforeUnmount } from 'vue'

const props = withDefaults(defineProps<{
  id?: string
  label?: string
  shortcut?: string
}>(), { id: '', label: '', shortcut: '' })

const emit = defineEmits<{ (e: 'run'): void }>()

function register() {
  if (!props.id) return
  lsCommandRegistry.set(props.id, { id: props.id, label: props.label, shortcut: props.shortcut, run: () => emit('run') })
}
function unregister() {
  if (props.id) lsCommandRegistry.delete(props.id)
}
onMounted(register)
onBeforeUnmount(unregister)
</script>

<template>
  <div class="ls-cmd" style="display: contents"><slot :run="() => emit('run')" /></div>
</template>