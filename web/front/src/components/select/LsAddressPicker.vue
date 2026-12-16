<script setup lang="ts">
/**
 * LsAddressPicker · 地址选择/录入
 * 收货地址、定位。
 */
withDefaults(defineProps<{
  modelValue: string
  placeholder?: string
  disabled?: boolean
}>(), { placeholder: '输入或选择地址', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

function onInput(ev: Event) {
  const v = (ev.target as HTMLInputElement).value
  emit('update:modelValue', v)
  emit('change', v)
}
</script>

<template>
  <div class="ls-addr">
    <input
      class="ls-addr__input"
      type="text"
      :value="modelValue"
      :placeholder="placeholder"
      :disabled="disabled"
      @input="onInput"
    >
    <i class="ls-addr__pin">⚑</i>
  </div>
</template>

<style scoped>
.ls-addr { position: relative; margin: 12px 0; max-width: 420px; }
.ls-addr__input {
  width: 100%; box-sizing: border-box; padding: 10px 36px 10px 12px; font-size: 13.5px;
  font-family: inherit; border-radius: 3px; border: 1px solid var(--border);
  background: var(--card); color: var(--text); transition: border-color .2s ease, background .35s ease;
}
.ls-addr__input:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-addr__input:disabled { opacity: .5; cursor: not-allowed; }
.ls-addr__input::placeholder { color: var(--muted); opacity: .6; }
.ls-addr__pin { position: absolute; right: 12px; top: 50%; transform: translateY(-50%); font-style: normal; color: var(--muted); }
</style>