<script setup lang="ts">
import { watch, onBeforeUnmount } from 'vue'

/**
 * LsDrawer · 抽屉
 * 侧滑/底部面板。
 */
const props = withDefaults(defineProps<{
  open?: boolean
  title?: string
  placement?: 'left' | 'right' | 'bottom'
  width?: string
  showClose?: boolean
  maskClosable?: boolean
}>(), { open: false, title: '', placement: 'right', width: '320px', showClose: true, maskClosable: true })

const emit = defineEmits<{ (e: 'update:open', v: boolean): void }>()
function close() { emit('update:open', false) }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape' && props.open) close() }
watch(() => props.open, (v) => {
  document.body.style.overflow = v ? 'hidden' : ''
  if (v) window.addEventListener('keydown', onKey)
  else window.removeEventListener('keydown', onKey)
}, { immediate: true })
onBeforeUnmount(() => { document.body.style.overflow = ''; window.removeEventListener('keydown', onKey) })
</script>

<template>
  <Teleport to="body">
    <Transition name="ls-drawer-mask">
      <div v-if="open" class="ls-drawer-mask" @click.self="maskClosable && close()" />
    </Transition>
    <Transition name="ls-drawer">
      <div
        v-if="open"
        class="ls-drawer"
        :class="`ls-drawer--${placement}`"
        :style="placement === 'bottom' ? { height: width } : { width }"
        role="dialog"
        aria-modal="true"
      >
        <header v-if="title || showClose" class="ls-drawer__head">
          <h3 class="ls-drawer__title">{{ title }}</h3>
          <button v-if="showClose" class="ls-drawer__close" type="button" aria-label="关闭" @click="close">×</button>
        </header>
        <div class="ls-drawer__body"><slot /></div>
        <footer v-if="$slots.footer" class="ls-drawer__foot"><slot name="footer" /></footer>
      </div>
    </Transition>
  </Teleport>
</template>

<style scoped>
.ls-drawer-mask { position: fixed; inset: 0; z-index: 2000; background: rgba(20, 20, 26, .45); }
.ls-drawer { position: fixed; z-index: 2001; top: 0; height: 100%; background: var(--card); display: flex; flex-direction: column; }
.ls-drawer--right { right: 0; border-left: 1px solid var(--border); }
.ls-drawer--left { left: 0; border-right: 1px solid var(--border); }
.ls-drawer--bottom { top: auto; bottom: 0; left: 0; right: 0; height: auto; border-top: 1px solid var(--border); border-radius: 12px 12px 0 0; }
.ls-drawer__head { display: flex; align-items: center; justify-content: space-between; padding: 16px 18px; border-bottom: 1px solid var(--border); }
.ls-drawer__title { margin: 0; font-size: 15px; color: var(--heading); }
.ls-drawer__close { border: none; background: transparent; color: var(--muted); cursor: pointer; font-size: 18px; padding: 0; }
.ls-drawer__body { flex: 1; padding: 18px; overflow-y: auto; }
.ls-drawer__foot { padding: 12px 18px; border-top: 1px solid var(--border); }
.ls-drawer-mask-enter-active, .ls-drawer-mask-leave-active { transition: opacity .2s ease; }
.ls-drawer-mask-enter-from, .ls-drawer-mask-leave-to { opacity: 0; }
.ls-drawer-enter-active, .ls-drawer-leave-active { transition: transform .25s ease; }
.ls-drawer--right.ls-drawer-enter-from, .ls-drawer--right.ls-drawer-leave-to { transform: translateX(100%); }
.ls-drawer--left.ls-drawer-enter-from, .ls-drawer--left.ls-drawer-leave-to { transform: translateX(-100%); }
.ls-drawer--bottom.ls-drawer-enter-from, .ls-drawer--bottom.ls-drawer-leave-to { transform: translateY(100%); }
</style>