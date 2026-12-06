<script setup lang="ts">
/**
 * LsFolderTabs · 文件夹标签页
 * 文件管理器式页签。
 */
export interface LsFolderTabItem { key: string; label: string; disabled?: boolean }

withDefaults(defineProps<{
  items?: LsFolderTabItem[]
  modelValue?: string | null
}>(), { items: () => [], modelValue: null })

const emit = defineEmits<{ (e: 'update:modelValue', v: string): void }>()
</script>

<template>
  <div class="ls-ft">
    <button
      v-for="item in items"
      :key="item.key"
      class="ls-ft__tab"
      :class="{ 'ls-ft__tab--active': item.key === modelValue }"
      :disabled="item.disabled"
      type="button"
      @click="emit('update:modelValue', item.key)"
    >{{ item.label }}</button>
  </div>
</template>

<style scoped>
.ls-ft { display: flex; gap: 4px; border-bottom: 1px solid var(--border); }
.ls-ft__tab {
  position: relative; padding: 9px 18px; font-family: inherit; font-size: 13px; font-weight: 600;
  border: 1px solid var(--border); border-bottom: none; cursor: pointer; background: var(--bg-deep);
  color: var(--muted); border-radius: 4px 4px 0 0; transition: color .15s ease, background .15s ease;
}
.ls-ft__tab:hover:not(:disabled) { color: var(--text); }
.ls-ft__tab:disabled { opacity: .45; cursor: not-allowed; }
.ls-ft__tab--active { color: var(--heading); background: var(--card); margin-bottom: -1px; padding-bottom: 10px; }
.ls-ft__tab--active::after { content: ''; position: absolute; left: 0; right: 0; top: -1px; height: 2px; background: var(--side, var(--core)); border-radius: 2px 2px 0 0; }
</style>