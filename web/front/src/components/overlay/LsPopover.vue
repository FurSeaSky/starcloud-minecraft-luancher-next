<script setup lang="ts">
/**
 * LsPopover · 悬浮浮层（基座）
 * 触发内容 + 悬浮面板。
 */
withDefaults(defineProps<{
  open?: boolean
  placement?: 'top' | 'bottom' | 'left' | 'right'
}>(), { open: false, placement: 'bottom' })

const emit = defineEmits<{ (e: 'update:open', v: boolean): void }>()
</script>

<template>
  <div class="ls-pop">
    <div class="ls-pop__trigger" @click="emit('update:open', !open)">
      <slot name="trigger" />
    </div>
    <Transition name="ls-pop">
      <div v-if="open" class="ls-pop__panel" :class="`ls-pop__panel--${placement}`">
        <slot />
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-pop { position: relative; display: inline-block; }
.ls-pop__trigger { cursor: pointer; }
.ls-pop__panel {
  position: absolute; z-index: 1400; min-width: 160px; padding: 8px;
  background: var(--card); border: 1px solid var(--border); border-radius: 4px; box-shadow: 0 12px 32px var(--shadow);
}
.ls-pop__panel--bottom { top: calc(100% + 6px); left: 0; }
.ls-pop__panel--top { bottom: calc(100% + 6px); left: 0; }
.ls-pop__panel--left { right: calc(100% + 6px); top: 0; }
.ls-pop__panel--right { left: calc(100% + 6px); top: 0; }
.ls-pop-enter-active, .ls-pop-leave-active { transition: opacity .15s ease, transform .15s ease; }
.ls-pop-enter-from, .ls-pop-leave-to { opacity: 0; transform: scale(.98); }
</style>