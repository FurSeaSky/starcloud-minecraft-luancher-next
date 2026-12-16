<script setup lang="ts">
/**
 * LsButton · 按钮
 * 颜色继承状态容器的 --side（倾诉冷 / 包容暖）；
 * 按压回弹来自全局 motion.css（.motion-btn）。
 */
withDefaults(defineProps<{
  /** primary 实底 | second 描边 | ghost 幽灵 */
  variant?: 'primary' | 'second' | 'ghost'
  size?: 'sm' | 'md'
  block?: boolean
  disabled?: boolean
}>(), { variant: 'primary', size: 'md', block: false, disabled: false })
</script>

<template>
  <button
    class="ls-btn motion-btn"
    :class="[`ls-btn--${variant}`, `ls-btn--${size}`, { 'ls-btn--block': block }]"
    :disabled="disabled"
    type="button"
  >
    <slot />
  </button>
</template>

<style scoped>
.ls-btn {
  font-family: inherit;
  font-size: 13.5px;
  font-weight: 600;
  letter-spacing: .02em;
  border: none;
  border-radius: 3px;
  cursor: pointer;
  transition:
    opacity .2s ease,
    transform .15s ease,
    background var(--motion-switch-fade, .15s) ease,
    color var(--motion-switch-fade, .15s) ease,
    border-color var(--motion-switch-fade, .15s) ease;
}
.ls-btn:disabled {
  opacity: .45;
  cursor: not-allowed;
  transform: none;
}
.ls-btn--sm { padding: 7px 14px; font-size: 12.5px; }
.ls-btn--md { padding: 11px 22px; }
.ls-btn--block { display: block; width: 100%; }

.ls-btn--primary {
  background: var(--side, var(--core));
  color: var(--on-side);
}
.ls-btn--primary:hover:not(:disabled) { opacity: .88; transform: translateY(-1px); }

.ls-btn--second {
  background: transparent;
  color: var(--side-text, var(--text));
  border: 1px solid var(--side, var(--core));
}
.ls-btn--second:hover:not(:disabled) { opacity: .85; transform: translateY(-1px); }

.ls-btn--ghost {
  background: transparent;
  color: var(--muted);
  border: 1px solid var(--border);
}
.ls-btn--ghost:hover:not(:disabled) { opacity: .8; transform: translateY(-1px); }
</style>
