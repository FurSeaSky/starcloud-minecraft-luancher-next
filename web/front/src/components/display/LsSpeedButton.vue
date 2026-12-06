<script setup lang="ts">
/**
 * LsSpeedButton · 连击/即时反馈按钮
 * 游戏化 CTA，强调即时反馈。
 */
withDefaults(defineProps<{
  variant?: 'primary' | 'second' | 'ghost'
  size?: 'sm' | 'md'
  disabled?: boolean
}>(), { variant: 'primary', size: 'md', disabled: false })

const emit = defineEmits<{ (e: 'click', ev: MouseEvent): void }>()
</script>

<template>
  <button
    class="ls-spd motion-btn"
    :class="[`ls-spd--${variant}`, `ls-spd--${size}`]"
    :disabled="disabled"
    type="button"
    @click="emit('click', $event)"
  >
    <slot />
  </button>
</template>

<style scoped>
.ls-spd {
  font-family: inherit; font-weight: 700; letter-spacing: .02em; border: none; border-radius: 3px; cursor: pointer;
  transition: transform .08s ease, opacity .2s ease, background var(--motion-switch-fade, .15s) ease, color var(--motion-switch-fade, .15s) ease;
}
.ls-spd:active:not(:disabled) { transform: scale(.94); }
.ls-spd:disabled { opacity: .45; cursor: not-allowed; }
.ls-spd--sm { padding: 7px 14px; font-size: 12.5px; }
.ls-spd--md { padding: 11px 22px; font-size: 13.5px; }
.ls-spd--primary { background: var(--side, var(--core)); color: var(--on-side); }
.ls-spd--second { background: transparent; color: var(--side-text, var(--text)); border: 1px solid var(--side, var(--core)); }
.ls-spd--ghost { background: transparent; color: var(--muted); border: 1px solid var(--border); }
</style>