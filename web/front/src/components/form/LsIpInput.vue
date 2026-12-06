<script setup lang="ts">
import { computed, ref } from 'vue'

/**
 * LsIpInput · 分格 IP 输入
 * 网络配置、白名单。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  disabled?: boolean
}>(), { disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const cells = ref<HTMLInputElement[]>([])

const octetList = computed(() => {
  const parts = props.modelValue.split('.')
  const out: string[] = []
  for (let i = 0; i < 4; i++) {
    const p = parts[i] ?? ''
    out.push(/^\d{1,3}$/.test(p) ? p : '')
  }
  return out
})

function setRef(el: Element | null, i: number) {
  if (el instanceof HTMLInputElement) cells.value[i] = el
}

function commit() {
  const arr = cells.value.map(el => el?.value ?? '').filter(Boolean)
  const joined = arr.join('.')
  emit('update:modelValue', joined)
  emit('change', joined)
}

function onInput(i: number, ev: Event) {
  const el = ev.target as HTMLInputElement
  el.value = el.value.replace(/\D/g, '').slice(0, 3)
  const n = Number(el.value)
  if (n > 255) el.value = '255'
  if (el.value.length === 3 && i < 3) cells.value[i + 1]?.focus()
  commit()
}
function onKey(i: number, ev: KeyboardEvent) {
  const el = ev.target as HTMLInputElement
  if (ev.key === '.' || ev.key === ' ') {
    ev.preventDefault()
    if (i < 3) cells.value[i + 1]?.focus()
  } else if (ev.key === 'Backspace' && !el.value && i > 0) {
    cells.value[i - 1]?.focus()
  }
}
</script>

<template>
  <div class="ls-ip" :class="{ 'ls-ip--disabled': disabled }">
    <template v-for="(val, i) in octetList" :key="i">
      <input
        :ref="(el) => setRef(el as Element | null, i)"
        class="ls-ip__cell"
        type="text"
        inputmode="numeric"
        maxlength="3"
        :value="val"
        :disabled="disabled"
        @input="onInput(i, $event)"
        @keydown="onKey(i, $event)"
      >
      <span v-if="i < 3" class="ls-ip__dot">.</span>
    </template>
  </div>
</template>

<style scoped>
.ls-ip {
  display: inline-flex;
  align-items: center;
  gap: 2px;
  margin: 8px 0;
}
.ls-ip--disabled { opacity: .5; }

.ls-ip__cell {
  width: 42px;
  height: 38px;
  box-sizing: border-box;
  text-align: center;
  font-size: 14px;
  font-weight: 600;
  font-family: inherit;
  font-variant-numeric: tabular-nums;
  border: 1px solid var(--border);
  border-radius: 3px;
  background: var(--card);
  color: var(--text);
  transition: border-color .2s ease, background .35s ease, color .35s ease;
}
.ls-ip__cell:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-ip__cell:disabled { cursor: not-allowed; }

.ls-ip__dot {
  font-size: 16px;
  font-weight: 700;
  color: var(--muted);
  padding: 0 2px;
  transition: color .35s ease;
}
</style>