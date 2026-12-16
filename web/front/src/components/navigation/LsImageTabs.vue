<script setup lang="ts">
/**
 * LsImageTabs · 图标标签页
 * 带图标/图片的页签。
 */
export interface LsImageTabItem { key: string; label: string; icon?: string; disabled?: boolean }

withDefaults(defineProps<{
  items?: LsImageTabItem[]
  modelValue?: string | null
}>(), { items: () => [], modelValue: null })

const emit = defineEmits<{ (e: 'update:modelValue', v: string): void }>()
</script>

<template>
  <div class="ls-it">
    <button
      v-for="item in items"
      :key="item.key"
      class="ls-it__tab"
      :class="{ 'ls-it__tab--active': item.key === modelValue }"
      :disabled="item.disabled"
      type="button"
      @click="emit('update:modelValue', item.key)"
    >
      <img v-if="item.icon" class="ls-it__icon" :src="item.icon" alt="">
      <span>{{ item.label }}</span>
    </button>
  </div>
</template>

<style scoped>
.ls-it { display: inline-flex; gap: 8px; }
.ls-it__tab {
  display: inline-flex; align-items: center; gap: 6px; padding: 8px 14px; font-family: inherit;
  font-size: 13px; font-weight: 600; border-radius: 3px; cursor: pointer; background: transparent;
  color: var(--muted); border: 1px solid transparent; transition: color .15s ease, border-color .15s ease, background .15s ease;
}
.ls-it__tab:hover:not(:disabled) { color: var(--text); }
.ls-it__tab:disabled { opacity: .45; cursor: not-allowed; }
.ls-it__tab--active { color: var(--side-text, var(--text)); background: var(--side-soft, var(--bg-deep)); border-color: var(--side, var(--core)); }
.ls-it__icon { width: 18px; height: 18px; border-radius: 3px; object-fit: cover; }
</style>