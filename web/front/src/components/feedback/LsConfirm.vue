<script setup lang="ts">
/**
 * LsConfirm · 确认弹窗
 * 二次确认。
 */
withDefaults(defineProps<{
  open?: boolean
  title?: string
  message?: string
  confirmLabel?: string
  cancelLabel?: string
  danger?: boolean
}>(), { open: false, title: '确认操作', message: '', confirmLabel: '确认', cancelLabel: '取消', danger: false })

const emit = defineEmits<{
  (e: 'update:open', v: boolean): void
  (e: 'confirm'): void
  (e: 'cancel'): void
}>()

function close() { emit('update:open', false) }
function ok() { emit('confirm'); close() }
function cancel() { emit('cancel'); close() }
</script>

<template>
  <Teleport to="body">
    <Transition name="ls-cf">
      <div v-if="open" class="ls-cf-mask" @click.self="cancel">
        <div class="ls-cf" role="dialog" aria-modal="true">
          <h3 class="ls-cf__title">{{ title }}</h3>
          <p class="ls-cf__msg">{{ message }}</p>
          <slot />
          <div class="ls-cf__actions">
            <button class="ls-cf__btn ls-cf__btn--ghost" type="button" @click="cancel">{{ cancelLabel }}</button>
            <button class="ls-cf__btn" :class="danger ? 'ls-cf__btn--danger' : 'ls-cf__btn--primary'" type="button" @click="ok">{{ confirmLabel }}</button>
          </div>
        </div>
      </div>
    </Transition>
  </Teleport>
</template>

<style scoped>
.ls-cf-mask { position: fixed; inset: 0; z-index: 2100; background: rgba(20, 20, 26, .45); display: flex; align-items: center; justify-content: center; padding: 24px; }
.ls-cf { width: 400px; max-width: 90vw; background: var(--card); border: 1px solid var(--border); border-radius: 6px; padding: 20px; box-shadow: 0 16px 48px var(--shadow); }
.ls-cf__title { margin: 0 0 8px; font-size: 16px; color: var(--heading); }
.ls-cf__msg { margin: 0 0 20px; font-size: 13.5px; color: var(--text); }
.ls-cf__actions { display: flex; justify-content: flex-end; gap: 10px; }
.ls-cf__btn { padding: 8px 18px; font-family: inherit; font-size: 13px; font-weight: 600; border-radius: 3px; cursor: pointer; }
.ls-cf__btn--ghost { background: transparent; color: var(--muted); border: 1px solid var(--border); }
.ls-cf__btn--primary { background: var(--side, var(--core)); color: var(--on-side); border: none; }
.ls-cf__btn--danger { background: #dc2626; color: #fff; border: none; }
.ls-cf-enter-active, .ls-cf-leave-active { transition: opacity .2s ease; }
.ls-cf-enter-from, .ls-cf-leave-to { opacity: 0; }
</style>