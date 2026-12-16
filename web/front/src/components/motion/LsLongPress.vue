<script setup lang="ts">
import { ref, onBeforeUnmount } from 'vue'

/**
 * LsLongPress · 长按触发
 */
const props = withDefaults(defineProps<{
  delay?: number
  disabled?: boolean
}>(), { delay: 500, disabled: false })

const emit = defineEmits<{ (e: 'longpress'): void }>()
let timer: number | undefined
const pressing = ref(false)

function clear() { if (timer) { window.clearTimeout(timer); timer = undefined } pressing.value = false }
function start() {
  if (props.disabled) return
  pressing.value = true
  timer = window.setTimeout(() => { emit('longpress'); clear() }, props.delay)
}
onBeforeUnmount(clear)
</script>

<template>
  <div class="ls-lp" @pointerdown="start" @pointerup="clear" @pointerleave="clear"><slot /></div>
</template>

<style scoped>
.ls-lp { touch-action: none; user-select: none; }
</style>