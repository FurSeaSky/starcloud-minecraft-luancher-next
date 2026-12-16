<script setup lang="ts">
import LsSelect from '../data/LsSelect.vue'

/**
 * LsPhoneInput · 区号+手机号组合输入
 * 注册、收货联系方式。
 */
export interface LsPhoneCode {
  code: string
  name: string
}

const props = withDefaults(defineProps<{
  modelValue: string
  code: string
  codes?: LsPhoneCode[]
  disabled?: boolean
}>(), {
  codes: () => [
    { code: '+86', name: '中国大陆' },
    { code: '+852', name: '中国香港' },
    { code: '+853', name: '中国澳门' },
    { code: '+1', name: '美国' },
  ],
  disabled: false,
})

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'update:code', v: string): void
}>()

const options = props.codes.map(c => ({ value: c.code, label: `${c.name} ${c.code}` }))

function onCode(v: string | number) {
  emit('update:code', String(v))
}
function onInput(ev: Event) {
  emit('update:modelValue', (ev.target as HTMLInputElement).value.replace(/[^0-9]/g, ''))
}
</script>

<template>
  <div class="ls-phone" :class="{ 'ls-phone--disabled': disabled }">
    <LsSelect
      class="ls-phone__code"
      :model-value="code"
      :options="options"
      :disabled="disabled"
      @update:model-value="onCode"
    />
    <input
      class="ls-phone__input"
      type="tel"
      :value="modelValue"
      :disabled="disabled"
      placeholder="手机号"
      @input="onInput"
    >
  </div>
</template>

<style scoped>
.ls-phone {
  display: flex;
  align-items: stretch;
  gap: 8px;
}
.ls-phone--disabled { opacity: .6; }

.ls-phone__code {
  margin: 0;
  min-width: 128px;
}

.ls-phone__input {
  flex: 1;
  min-width: 0;
  box-sizing: border-box;
  padding: 10px 12px;
  font-size: 13.5px;
  font-family: inherit;
  font-variant-numeric: tabular-nums;
  border-radius: 3px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--text);
  transition: border-color .2s ease, background .35s ease, color .35s ease;
}
.ls-phone__input:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-phone__input:disabled { cursor: not-allowed; }
</style>