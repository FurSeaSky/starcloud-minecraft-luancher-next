<script setup lang="ts">
/**
 * LsTabs · 标签页
 * 内容切换。
 */
export interface LsTabItem { key: string; label: string; disabled?: boolean }

withDefaults(defineProps<{
  items?: LsTabItem[]
  modelValue?: string | null
  variant?: 'line' | 'pill'
}>(), { items: () => [], modelValue: null, variant: 'line' })

const emit = defineEmits<{ (e: 'update:modelValue', v: string): void }>()
</script>

<template>
  <div class="ls-tabs" :class="`ls-tabs--${variant}`" role="tablist">
    <button
      v-for="item in items"
      :key="item.key"
      class="ls-tabs__item"
      :class="{ 'ls-tabs__item--active': item.key === modelValue }"
      :disabled="item.disabled"
      role="tab"
      type="button"
      @click="emit('update:modelValue', item.key)"
    >{{ item.label }}</button>
  </div>
</template>

<style scoped>
.ls-tabs { display: inline-flex; gap: 4px; }
.ls-tabs__item {
  padding: 8px 16px; font-family: inherit; font-size: 13px; font-weight: 600; border: none; cursor: pointer;
  background: transparent; color: var(--muted); border-radius: 3px; transition: color .15s ease, background .15s ease;
}
.ls-tabs__item:hover:not(:disabled) { color: var(--text); }
.ls-tabs__item:disabled { opacity: .45; cursor: not-allowed; }
.ls-tabs--line .ls-tabs__item--active { color: var(--side-text, var(--text)); box-shadow: inset 0 -2px 0 var(--side, var(--core)); }
.ls-tabs--pill .ls-tabs__item--active { color: var(--on-side); background: var(--side, var(--core)); }
</style>