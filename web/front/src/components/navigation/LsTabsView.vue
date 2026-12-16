<script setup lang="ts">
/**
 * LsTabsView · 标签页 + 内容区
 * 完整页签容器。
 */
export interface LsTabsViewItem { key: string; label: string; disabled?: boolean }

withDefaults(defineProps<{
  items?: LsTabsViewItem[]
  modelValue?: string | null
}>(), { items: () => [], modelValue: null })

const emit = defineEmits<{ (e: 'update:modelValue', v: string): void }>()
</script>

<template>
  <div class="ls-tv">
    <div class="ls-tv__bar" role="tablist">
      <button
        v-for="item in items"
        :key="item.key"
        class="ls-tv__tab"
        :class="{ 'ls-tv__tab--active': item.key === modelValue }"
        :disabled="item.disabled"
        type="button"
        @click="emit('update:modelValue', item.key)"
      >{{ item.label }}</button>
    </div>
    <div class="ls-tv__panel">
      <slot :active="modelValue" />
    </div>
  </div>
</template>

<style scoped>
.ls-tv { border: 1px solid var(--border); border-radius: 4px; overflow: hidden; }
.ls-tv__bar { display: flex; gap: 2px; background: var(--bg-deep); border-bottom: 1px solid var(--border); padding: 4px 6px 0; }
.ls-tv__tab {
  padding: 9px 16px; font-family: inherit; font-size: 13px; font-weight: 600; border: none; cursor: pointer;
  background: transparent; color: var(--muted); border-radius: 4px 4px 0 0; transition: color .15s ease, background .15s ease;
}
.ls-tv__tab--active { color: var(--heading); background: var(--card); }
.ls-tv__tab:disabled { opacity: .45; cursor: not-allowed; }
.ls-tv__panel { padding: 16px; }
</style>