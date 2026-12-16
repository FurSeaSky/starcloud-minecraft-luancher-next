<script setup lang="ts">
import { watch, onBeforeUnmount } from 'vue'

/**
 * LsDialog · 模态弹窗
 * 遮罩 + 任意内容；v-model:open 控制开关；
 * 内容与底部按钮全部由使用方注入（组件不含固定文案）。
 */
const props = withDefaults(defineProps<{
  open: boolean
  title?: string
  width?: string
  /** 点击遮罩是否关闭 */
  maskClosable?: boolean
  /** 是否显示关闭按钮 */
  showClose?: boolean
}>(), { title: '', width: '440px', maskClosable: true, showClose: true })

const emit = defineEmits<{
  (e: 'update:open', v: boolean): void
}>()

function close() { emit('update:open', false) }
function onKey(e: KeyboardEvent) {
  if (e.key === 'Escape' && props.open) close()
}

watch(() => props.open, (v) => {
  document.body.style.overflow = v ? 'hidden' : ''
  if (v) window.addEventListener('keydown', onKey)
  else window.removeEventListener('keydown', onKey)
}, { immediate: true })

onBeforeUnmount(() => {
  document.body.style.overflow = ''
  window.removeEventListener('keydown', onKey)
})
</script>

<template>
  <Teleport to="body">
    <Transition name="ls-dialog">
      <div
        v-if="open"
        class="ls-dialog-mask"
        @click.self="maskClosable && close()"
      >
        <div class="ls-dialog" role="dialog" aria-modal="true" :style="{ width }">
          <header v-if="title || showClose" class="ls-dialog__head">
            <slot name="title">
              <h3 class="ls-dialog__title">{{ title }}</h3>
            </slot>
            <button v-if="showClose" class="ls-dialog__close" type="button" aria-label="close" @click="close">
              ✕
            </button>
          </header>
          <div class="ls-dialog__body">
            <slot />
          </div>
          <footer v-if="$slots.footer" class="ls-dialog__foot">
            <slot name="footer" />
          </footer>
        </div>
      </div>
    </Transition>
  </Teleport>
</template>

<style scoped>
.ls-dialog-mask {
  position: fixed;
  inset: 0;
  z-index: 2000;
  background: rgba(20, 20, 26, .45);
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 24px;
}

.ls-dialog {
  max-width: calc(100vw - 48px);
  max-height: calc(100vh - 96px);
  display: flex;
  flex-direction: column;
  background: var(--card);
  border: 1px solid var(--border);
  border-radius: 6px;
  box-shadow: 0 12px 40px var(--shadow);
  overflow: hidden;
  transition: background var(--motion-switch-fade, .15s) ease, border-color .35s ease;
}

.ls-dialog__head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  padding: 18px 22px 0;
}
.ls-dialog__title {
  font-size: 15px;
  font-weight: 700;
  color: var(--heading);
  margin: 0;
  transition: color .35s ease;
}
.ls-dialog__close {
  flex-shrink: 0;
  width: 26px; height: 26px;
  border: none;
  border-radius: 3px;
  background: transparent;
  color: var(--muted);
  font-size: 12px;
  cursor: pointer;
  transition: background .2s ease, color .2s ease;
}
.ls-dialog__close:hover { background: var(--bg-deep); color: var(--text); }

.ls-dialog__body {
  padding: 14px 22px 20px;
  font-size: 14px;
  line-height: 1.75;
  color: var(--text);
  overflow-y: auto;
}

.ls-dialog__foot {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  padding: 14px 22px 18px;
  border-top: 1px solid var(--border);
}

/* 过渡：遮罩淡入 + 面板轻浮起 */
.ls-dialog-enter-active,
.ls-dialog-leave-active { transition: opacity .22s ease; }
.ls-dialog-enter-active .ls-dialog,
.ls-dialog-leave-active .ls-dialog { transition: transform .22s var(--motion-ease, cubic-bezier(.4, 0, .2, 1)); }
.ls-dialog-enter-from,
.ls-dialog-leave-to { opacity: 0; }
.ls-dialog-enter-from .ls-dialog,
.ls-dialog-leave-to .ls-dialog { transform: translateY(10px) scale(.985); }
</style>
