<script setup lang="ts">
/**
 * LsCardTabs · 卡片式标签页
 * 大卡片切换。
 */
export interface LsCardTabItem { key: string; title: string; desc?: string; disabled?: boolean }

withDefaults(defineProps<{
  items?: LsCardTabItem[]
  modelValue?: string | null
}>(), { items: () => [], modelValue: null })

const emit = defineEmits<{ (e: 'update:modelValue', v: string): void }>()
</script>

<template>
  <div class="ls-ct">
    <button
      v-for="item in items"
      :key="item.key"
      class="ls-ct__card"
      :class="{ 'ls-ct__card--active': item.key === modelValue }"
      :disabled="item.disabled"
      type="button"
      @click="emit('update:modelValue', item.key)"
    >
      <span class="ls-ct__title">{{ item.title }}</span>
      <span v-if="item.desc" class="ls-ct__desc">{{ item.desc }}</span>
    </button>
  </div>
</template>

<style scoped>
.ls-ct { display: grid; grid-auto-flow: column; gap: 10px; }
.ls-ct__card {
  display: flex; flex-direction: column; gap: 4px; padding: 14px 16px; font-family: inherit; text-align: left;
  border-radius: 4px; cursor: pointer; background: var(--card); border: 1px solid var(--border);
  transition: border-color .15s ease, box-shadow .15s ease;
}
.ls-ct__card:hover:not(:disabled) { border-color: var(--side, var(--core)); }
.ls-ct__card:disabled { opacity: .45; cursor: not-allowed; }
.ls-ct__card--active { border-color: var(--side, var(--core)); box-shadow: 0 0 0 1px var(--side, var(--core)); }
.ls-ct__title { font-size: 13.5px; font-weight: 700; color: var(--heading); }
.ls-ct__desc { font-size: 12px; color: var(--muted); }
</style>