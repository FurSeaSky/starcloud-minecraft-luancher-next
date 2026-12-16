<script setup lang="ts">
import { ref, watch } from 'vue'

/**
 * LsPromptDialog · 输入弹窗
 * 命名、备注输入。
 */
const props = withDefaults(defineProps<{
  open?: boolean
  title?: string
  placeholder?: string
  modelValue?: string
  confirmLabel?: string
  cancelLabel?: string
}>(), { open: false, title: '请输入', placeholder: '', modelValue: '', confirmLabel: '确定', cancelLabel: '取消' })

const emit = defineEmits<{
  (e: 'update:open', v: boolean): void
  (e: 'update:modelValue', v: string): void
  (e: 'confirm', v: string): void
  (e: 'cancel'): void
}>()

const text = ref(props.modelValue)
watch(() => props.open, (v) => { if (v) text.value = props.modelValue })

function ok() { emit('update:modelValue', text.value); emit('confirm', text.value); emit('update:open', false) }
function cancel() { emit('cancel'); emit('update:open', false) }
</script>

<template>
  <Teleport to="body">
    <Transition name="ls-pd">
      <div v-if="open" class="ls-pd-mask" @click.self="cancel">
        <div class="ls-pd" role="dialog" aria-modal="true">
          <h3 class="ls-pd__title">{{ title }}</h3>
          <input v-model="text" class="ls-pd__input" :placeholder="placeholder" @keydown.enter="ok">
          <div class="ls-pd__actions">
            <button class="ls-pd__btn ls-pd__btn--ghost" type="button" @click="cancel">{{ cancelLabel }}</button>
            <button class="ls-pd__btn ls-pd__btn--primary" type="button" @click="ok">{{ confirmLabel }}</button>
          </div>
        </div>
      </div>
    </Transition>
  </Teleport>
</template>

<style scoped>
.ls-pd-mask { position: fixed; inset: 0; z-index: 2100; background: rgba(20, 20, 26, .45); display: flex; align-items: center; justify-content: center; padding: 24px; }
.ls-pd { width: 400px; max-width: 90vw; background: var(--card); border: 1px solid var(--border); border-radius: 6px; padding: 20px; box-shadow: 0 16px 48px var(--shadow); }
.ls-pd__title { margin: 0 0 12px; font-size: 16px; color: var(--heading); }
.ls-pd__input { width: 100%; padding: 10px 12px; font-size: 14px; color: var(--text); background: var(--bg); border: 1px solid var(--border); border-radius: 3px; box-sizing: border-box; font-family: inherit; }
.ls-pd__input:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-pd__actions { display: flex; justify-content: flex-end; gap: 10px; margin-top: 16px; }
.ls-pd__btn { padding: 8px 18px; font-family: inherit; font-size: 13px; font-weight: 600; border-radius: 3px; cursor: pointer; }
.ls-pd__btn--ghost { background: transparent; color: var(--muted); border: 1px solid var(--border); }
.ls-pd__btn--primary { background: var(--side, var(--core)); color: var(--on-side); border: none; }
.ls-pd-enter-active, .ls-pd-leave-active { transition: opacity .2s ease; }
.ls-pd-enter-from, .ls-pd-leave-to { opacity: 0; }
</style>