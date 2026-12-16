<script setup lang="ts">
/**
 * LsCapsuleButton · 胶囊形按钮/标签
 * 轻量操作、筛选 chip。
 */
withDefaults(defineProps<{
  variant?: 'solid' | 'outline' | 'ghost'
  size?: 'sm' | 'md'
  active?: boolean
  disabled?: boolean
}>(), { variant: 'outline', size: 'md', active: false, disabled: false })

const emit = defineEmits<{ (e: 'click', ev: MouseEvent): void }>()
</script>

<template>
  <button
    class="ls-cb"
    :class="[`ls-cb--${variant}`, `ls-cb--${size}`, { 'ls-cb--active': active }]"
    type="button"
    :disabled="disabled"
    @click="emit('click', $event)"
  >
    <slot />
  </button>
</template>

<style scoped>
.ls-cb {
  display: inline-flex; align-items: center; gap: 6px;
  font-family: inherit; font-weight: 600; letter-spacing: .03em;
  border-radius: 999px; cursor: pointer; border: 1px solid transparent;
  transition: background .15s ease, color .15s ease, border-color .15s ease, transform .15s ease;
}
.ls-cb:disabled { opacity: .45; cursor: not-allowed; }
.ls-cb--sm { padding: 4px 12px; font-size: 12px; }
.ls-cb--md { padding: 7px 16px; font-size: 12.5px; }
.ls-cb--outline { background: transparent; color: var(--side-text, var(--text)); border-color: var(--side, var(--core)); }
.ls-cb--ghost { background: transparent; color: var(--muted); border-color: var(--border); }
.ls-cb--solid, .ls-cb--active { background: var(--side, var(--core)); color: var(--on-side); border-color: var(--side, var(--core)); }
.ls-cb:hover:not(:disabled) { transform: translateY(-1px); }
</style>