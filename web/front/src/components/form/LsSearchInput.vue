<script setup lang="ts">
/**
 * LsSearchInput · 搜索输入
 * 带搜索图标 + 清除按钮；列表筛选、全局搜索。
 */
withDefaults(defineProps<{
  modelValue: string
  placeholder?: string
  disabled?: boolean
}>(), { placeholder: '搜索…', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'search', v: string): void
  (e: 'clear'): void
}>()

function onInput(ev: Event) {
  emit('update:modelValue', (ev.target as HTMLInputElement).value)
}
function onKeydown(ev: KeyboardEvent) {
  if (ev.key === 'Enter') emit('search', (ev.target as HTMLInputElement).value)
}
</script>

<template>
  <div class="ls-search">
    <i class="ls-search__icon" aria-hidden="true" />
    <input
      class="ls-search__input"
      type="search"
      :value="modelValue"
      :placeholder="placeholder"
      :disabled="disabled"
      @input="onInput"
      @keydown="onKeydown"
    >
    <button
      v-if="modelValue"
      class="ls-search__clear"
      type="button"
      aria-label="清除"
      @click="emit('update:modelValue', ''); emit('clear')"
    >✕</button>
  </div>
</template>

<style scoped>
.ls-search {
  position: relative;
  display: flex;
  align-items: center;
  margin: 12px 0;
}

.ls-search__icon {
  position: absolute;
  left: 12px;
  width: 11px;
  height: 11px;
  border: 1.5px solid var(--muted);
  border-radius: 50%;
  pointer-events: none;
  opacity: .7;
}
.ls-search__icon::after {
  content: '';
  position: absolute;
  right: -4px;
  bottom: -3px;
  width: 6px;
  height: 1.5px;
  background: var(--muted);
  transform: rotate(45deg);
}

.ls-search__input {
  width: 100%;
  box-sizing: border-box;
  padding: 10px 34px 10px 34px;
  font-size: 13.5px;
  font-family: inherit;
  border-radius: 999px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--text);
  transition: border-color .2s ease, background .35s ease, color .35s ease;
}
.ls-search__input::-webkit-search-cancel-button { display: none; }
.ls-search__input::placeholder { color: var(--muted); opacity: .6; }
.ls-search__input:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-search__input:disabled { opacity: .5; cursor: not-allowed; }

.ls-search__clear {
  position: absolute;
  right: 8px;
  width: 22px;
  height: 22px;
  border: none;
  border-radius: 50%;
  background: transparent;
  color: var(--muted);
  font-size: 11px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: color .2s ease, background .2s ease;
}
.ls-search__clear:hover { background: var(--bg-deep); color: var(--text); }
</style>