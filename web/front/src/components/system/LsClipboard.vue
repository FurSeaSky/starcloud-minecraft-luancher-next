<script setup lang="ts">
/**
 * LsClipboard · 剪贴板读写
 */
const emit = defineEmits<{ (e: 'error', err: unknown): void }>()

async function read(): Promise<string> {
  try { return await navigator.clipboard.readText() }
  catch (err) { emit('error', err); return '' }
}
async function write(text: string): Promise<boolean> {
  try { await navigator.clipboard.writeText(text); return true }
  catch (err) { emit('error', err); return false }
}
</script>

<template>
  <div class="ls-cb" style="display: contents"><slot :read="read" :write="write" /></div>
</template>