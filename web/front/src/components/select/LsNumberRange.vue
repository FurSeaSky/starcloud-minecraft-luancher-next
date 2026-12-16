<script setup lang="ts">
/**
 * LsNumberRange · 数值区间
 * 价格、数量范围。
 */
const props = withDefaults(defineProps<{
  min: number | null
  max: number | null
  placeholderMin?: string
  placeholderMax?: string
  disabled?: boolean
}>(), { placeholderMin: '最小值', placeholderMax: '最大值', disabled: false })

const emit = defineEmits<{
  (e: 'update:min', v: number | null): void
  (e: 'update:max', v: number | null): void
}>()

function fmt(v: number | null): string { return v === null ? '' : String(v) }
function onMin(ev: Event) {
  const s = (ev.target as HTMLInputElement).value
  emit('update:min', s === '' ? null : Number(s))
}
function onMax(ev: Event) {
  const s = (ev.target as HTMLInputElement).value
  emit('update:max', s === '' ? null : Number(s))
}
</script>

<template>
  <div class="ls-nr">
    <input
      class="ls-nr__input"
      type="number"
      :value="fmt(min)"
      :placeholder="placeholderMin"
      :disabled="disabled"
      @input="onMin"
    >
    <span class="ls-nr__sep">—</span>
    <input
      class="ls-nr__input"
      type="number"
      :value="fmt(max)"
      :placeholder="placeholderMax"
      :disabled="disabled"
      @input="onMax"
    >
  </div>
</template>

<style scoped>
.ls-nr { display: flex; align-items: center; gap: 8px; margin: 12px 0; max-width: 320px; }
.ls-nr__input {
  flex: 1; min-width: 0; box-sizing: border-box; padding: 10px 12px; font-size: 13.5px;
  font-family: inherit; border-radius: 3px; border: 1px solid var(--border);
  background: var(--card); color: var(--text); transition: border-color .2s ease, background .35s ease;
}
.ls-nr__input:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-nr__input:disabled { opacity: .5; cursor: not-allowed; }
.ls-nr__sep { color: var(--muted); font-size: 13px; }
</style>