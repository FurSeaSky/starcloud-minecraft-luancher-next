<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsPopconfirm · 锚定轻确认
 * 行内删除确认。
 */
withDefaults(defineProps<{
  title?: string
  confirmLabel?: string
  cancelLabel?: string
  placement?: 'top' | 'bottom'
}>(), { title: '确认此操作？', confirmLabel: '确认', cancelLabel: '取消', placement: 'top' })

const emit = defineEmits<{ (e: 'confirm'): void; (e: 'cancel'): void }>()
const open = ref(false)

function ok() { emit('confirm'); open.value = false }
function cancel() { emit('cancel'); open.value = false }
</script>

<template>
  <span class="ls-pcf">
    <span class="ls-pcf__trigger" @click="open = !open"><slot /></span>
    <Transition name="ls-pcf">
      <span v-if="open" class="ls-pcf__box" :class="`ls-pcf__box--${placement}`">
        <span class="ls-pcf__title">{{ title }}</span>
        <span class="ls-pcf__actions">
          <button class="ls-pcf__btn ls-pcf__btn--ghost" type="button" @click="cancel">{{ cancelLabel }}</button>
          <button class="ls-pcf__btn ls-pcf__btn--primary" type="button" @click="ok">{{ confirmLabel }}</button>
        </span>
      </span>
    </Transition>
  </span>
</template>

<style scoped>
.ls-pcf { position: relative; display: inline-flex; }
.ls-pcf__trigger { cursor: pointer; display: inline-flex; }
.ls-pcf__box {
  position: absolute; z-index: 1400; display: flex; flex-direction: column; gap: 8px; padding: 10px 12px;
  background: var(--card); border: 1px solid var(--border); border-radius: 4px; box-shadow: 0 12px 32px var(--shadow);
}
.ls-pcf__box--top { bottom: calc(100% + 6px); left: 0; }
.ls-pcf__box--bottom { top: calc(100% + 6px); left: 0; }
.ls-pcf__title { font-size: 13px; color: var(--text); }
.ls-pcf__actions { display: flex; gap: 6px; }
.ls-pcf__btn { padding: 5px 12px; font-family: inherit; font-size: 12px; font-weight: 600; border-radius: 3px; cursor: pointer; }
.ls-pcf__btn--ghost { background: transparent; color: var(--muted); border: 1px solid var(--border); }
.ls-pcf__btn--primary { background: var(--side, var(--core)); color: var(--on-side); border: none; }
.ls-pcf-enter-active, .ls-pcf-leave-active { transition: opacity .15s ease, transform .15s ease; }
.ls-pcf-enter-from, .ls-pcf-leave-to { opacity: 0; transform: scale(.96); }
</style>