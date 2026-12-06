<script setup lang="ts">
/**
 * LsDrawerConfirm · 抽屉确认
 * 底部抽屉式确认。
 */
withDefaults(defineProps<{
  open?: boolean
  title?: string
  message?: string
  confirmLabel?: string
  cancelLabel?: string
}>(), { open: false, title: '确认操作', message: '', confirmLabel: '确认', cancelLabel: '取消' })

const emit = defineEmits<{
  (e: 'update:open', v: boolean): void
  (e: 'confirm'): void
  (e: 'cancel'): void
}>()

function ok() { emit('confirm'); emit('update:open', false) }
function cancel() { emit('cancel'); emit('update:open', false) }
</script>

<template>
  <Teleport to="body">
    <Transition name="ls-dc">
      <div v-if="open" class="ls-dc-mask" @click.self="cancel">
        <div class="ls-dc">
          <h3 class="ls-dc__title">{{ title }}</h3>
          <p class="ls-dc__msg">{{ message }}</p>
          <div class="ls-dc__actions">
            <button class="ls-dc__btn ls-dc__btn--ghost" type="button" @click="cancel">{{ cancelLabel }}</button>
            <button class="ls-dc__btn ls-dc__btn--primary" type="button" @click="ok">{{ confirmLabel }}</button>
          </div>
        </div>
      </div>
    </Transition>
  </Teleport>
</template>

<style scoped>
.ls-dc-mask { position: fixed; inset: 0; z-index: 2100; background: rgba(20, 20, 26, .45); display: flex; align-items: flex-end; justify-content: center; }
.ls-dc { width: 100%; max-width: 560px; background: var(--card); border-radius: 8px 8px 0 0; padding: 20px; border: 1px solid var(--border); box-shadow: 0 -8px 32px var(--shadow); }
.ls-dc__title { margin: 0 0 8px; font-size: 16px; color: var(--heading); }
.ls-dc__msg { margin: 0 0 20px; font-size: 13.5px; color: var(--text); }
.ls-dc__actions { display: flex; gap: 10px; }
.ls-dc__btn { flex: 1; padding: 11px; font-family: inherit; font-size: 13.5px; font-weight: 600; border-radius: 3px; cursor: pointer; }
.ls-dc__btn--ghost { background: transparent; color: var(--muted); border: 1px solid var(--border); }
.ls-dc__btn--primary { background: var(--side, var(--core)); color: var(--on-side); border: none; }
.ls-dc-enter-active, .ls-dc-leave-active { transition: opacity .2s ease; }
.ls-dc-enter-from, .ls-dc-leave-to { opacity: 0; }
</style>