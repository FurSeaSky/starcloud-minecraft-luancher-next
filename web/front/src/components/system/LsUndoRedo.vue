<script setup lang="ts">
/**
 * LsUndoRedo · 撤销/重做控制
 */
withDefaults(defineProps<{
  canUndo?: boolean
  canRedo?: boolean
}>(), { canUndo: false, canRedo: false })

const emit = defineEmits<{ (e: 'undo'): void; (e: 'redo'): void }>()
</script>

<template>
  <div class="ls-ur">
    <button class="ls-ur__btn" type="button" :disabled="!canUndo" @click="emit('undo')">撤销</button>
    <button class="ls-ur__btn" type="button" :disabled="!canRedo" @click="emit('redo')">重做</button>
  </div>
</template>

<style scoped>
.ls-ur { display: inline-flex; gap: 6px; }
.ls-ur__btn { padding: 5px 10px; font-family: inherit; font-size: 13px; color: var(--text); background: var(--card); border: 1px solid var(--border); border-radius: 4px; cursor: pointer; }
.ls-ur__btn:disabled { opacity: .45; cursor: not-allowed; }
</style>