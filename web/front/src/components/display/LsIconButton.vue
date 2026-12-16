<script setup lang="ts">
/**
 * LsIconButton · 仅图标按钮
 * 工具栏、紧凑操作区。
 */
withDefaults(defineProps<{
  variant?: 'ghost' | 'second' | 'primary'
  size?: 'sm' | 'md'
  disabled?: boolean
  label?: string
}>(), { variant: 'ghost', size: 'md', disabled: false, label: '' })

const emit = defineEmits<{ (e: 'click', ev: MouseEvent): void }>()
</script>

<template>
  <button
    class="ls-ib"
    :class="[`ls-ib--${variant}`, `ls-ib--${size}`]"
    type="button"
    :disabled="disabled"
    :aria-label="label || undefined"
    @click="emit('click', $event)"
  >
    <slot />
  </button>
</template>

<style scoped>
.ls-ib {
  display: inline-flex; align-items: center; justify-content: center;
  font-family: inherit; border-radius: 3px; cursor: pointer;
  transition: background .15s ease, color .15s ease, border-color .15s ease, transform .15s ease;
}
.ls-ib:disabled { opacity: .45; cursor: not-allowed; }
.ls-ib--sm { width: 28px; height: 28px; font-size: 14px; }
.ls-ib--md { width: 34px; height: 34px; font-size: 16px; }
.ls-ib--ghost { background: transparent; color: var(--muted); border: 1px solid var(--border); }
.ls-ib--ghost:hover:not(:disabled) { color: var(--text); border-color: var(--side, var(--core)); }
.ls-ib--second { background: transparent; color: var(--side-text, var(--text)); border: 1px solid var(--side, var(--core)); }
.ls-ib--second:hover:not(:disabled) { transform: translateY(-1px); }
.ls-ib--primary { background: var(--side, var(--core)); color: var(--on-side); border: 1px solid transparent; }
.ls-ib--primary:hover:not(:disabled) { opacity: .88; transform: translateY(-1px); }
</style>