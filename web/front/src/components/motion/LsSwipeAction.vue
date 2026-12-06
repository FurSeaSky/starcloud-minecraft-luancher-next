<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsSwipeAction · 滑动操作
 */
withDefaults(defineProps<{
  actionLabel?: string
}>(), { actionLabel: '删除' })

const emit = defineEmits<{ (e: 'action'): void }>()
const offset = ref(0)
let startX = 0
let baseX = 0
let dragging = false

function down(e: PointerEvent) {
  dragging = true
  startX = e.clientX
  baseX = offset.value
}
function move(e: PointerEvent) {
  if (!dragging) return
  offset.value = Math.min(0, Math.max(-80, baseX + e.clientX - startX))
}
function up() {
  dragging = false
  if (offset.value < -40) offset.value = -80
  else offset.value = 0
}
function act() {
  offset.value = 0
  emit('action')
}
</script>

<template>
  <div class="ls-swipe">
    <button class="ls-swipe__action" type="button" @click="act">{{ actionLabel }}</button>
    <div
      class="ls-swipe__content"
      :style="{ transform: `translateX(${offset}px)` }"
      @pointerdown="down"
      @pointermove="move"
      @pointerup="up"
    >
      <slot />
    </div>
  </div>
</template>

<style scoped>
.ls-swipe { position: relative; overflow: hidden; }
.ls-swipe__action { position: absolute; top: 0; right: 0; bottom: 0; width: 80px; border: none; background: #dc2626; color: #fff; cursor: pointer; font-family: inherit; font-size: 13px; }
.ls-swipe__content { position: relative; background: var(--card); transition: transform .2s ease; }
</style>