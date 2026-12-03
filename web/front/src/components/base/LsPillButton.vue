<script setup lang="ts">
/**
 * LsPillButton · 胶囊按钮
 * 胶囊外形的按钮，可承载「选中」态（用于分段切换）。
 * 颜色继承状态容器的 --side。
 */
withDefaults(defineProps<{
  /** solid 实底 | outline 描边 | ghost 幽灵 */
  variant?: 'solid' | 'outline' | 'ghost'
  /** 选中态（视觉上强调为实底胶囊） */
  active?: boolean
  disabled?: boolean
}>(), { variant: 'outline', active: false, disabled: false })

const emit = defineEmits<{
  (e: 'click', ev: MouseEvent): void
}>()
</script>

<template>
  <button
    class="ls-pill"
    :class="[`ls-pill--${variant}`, { 'ls-pill--active': active }]"
    :disabled="disabled"
    type="button"
    @click="emit('click', $event)"
  >
    <slot />
  </button>
</template>

<style scoped>
.ls-pill {
  font-family: inherit;
  font-size: 12.5px;
  font-weight: 600;
  letter-spacing: .04em;
  padding: 8px 18px;
  border-radius: 999px;
  cursor: pointer;
  border: 1px solid transparent;
  background: transparent;
  color: var(--side-text, var(--text));
  transition:
    opacity .2s ease,
    transform .15s ease,
    background var(--motion-switch-fade, .15s) ease,
    color var(--motion-switch-fade, .15s) ease,
    border-color var(--motion-switch-fade, .15s) ease,
    box-shadow .2s ease;
}
.ls-pill:hover:not(:disabled) { opacity: .88; transform: translateY(-1px); }
.ls-pill:disabled { opacity: .45; cursor: not-allowed; }

.ls-pill--outline { border-color: var(--side, var(--core)); }
.ls-pill--ghost { color: var(--muted); border-color: var(--border); }

.ls-pill--active,
.ls-pill--solid {
  background: var(--side, var(--core));
  border-color: var(--side, var(--core));
  color: var(--on-side);
}
.ls-pill--active { box-shadow: 0 2px 8px var(--shadow); }
</style>
