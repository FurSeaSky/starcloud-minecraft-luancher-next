<script setup lang="ts">
/**
 * LsSegmented · 分段切换
 * 2~5 个互斥视图/筛选切换。
 */
const props = withDefaults(defineProps<{
  modelValue: string | number
  options?: { value: string | number; label: string; disabled?: boolean }[]
  disabled?: boolean
}>(), { options: () => [], disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string | number): void
  (e: 'change', v: string | number): void
}>()

function pick(v: string | number) {
  if (props.disabled) return
  emit('update:modelValue', v)
  emit('change', v)
}
</script>

<template>
  <div class="ls-seg" :class="{ 'ls-seg--disabled': disabled }" role="tablist">
    <button
      v-for="o in options"
      :key="o.value"
      class="ls-seg__item"
      :class="{ 'ls-seg__item--on': modelValue === o.value }"
      type="button"
      role="tab"
      :aria-selected="modelValue === o.value"
      :disabled="o.disabled || disabled"
      @click="pick(o.value)"
    >{{ o.label }}</button>
  </div>
</template>

<style scoped>
.ls-seg {
  display: inline-flex; padding: 3px; gap: 2px; margin: 12px 0;
  border: 1px solid var(--border); border-radius: 4px; background: var(--bg-deep);
}
.ls-seg--disabled { opacity: .5; pointer-events: none; }
.ls-seg__item {
  padding: 7px 16px; border: none; border-radius: 3px; background: transparent; color: var(--muted);
  font-size: 13px; font-family: inherit; cursor: pointer; transition: all .18s ease;
}
.ls-seg__item:hover:not(:disabled) { color: var(--text); }
.ls-seg__item--on { background: var(--side, var(--core)); color: var(--on-side); font-weight: 700; }
.ls-seg__item:disabled { opacity: .4; cursor: not-allowed; }
</style>