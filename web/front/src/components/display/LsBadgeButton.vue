<script setup lang="ts">
/**
 * LsBadgeButton · 带徽标的按钮
 * 按钮附带计数/状态。
 */
withDefaults(defineProps<{
  count?: number
  max?: number
  dot?: boolean
  variant?: 'primary' | 'second' | 'ghost'
  disabled?: boolean
}>(), { count: 0, max: 99, dot: false, variant: 'ghost', disabled: false })

const emit = defineEmits<{ (e: 'click', ev: MouseEvent): void }>()
</script>

<template>
  <button
    class="ls-bb"
    :class="`ls-bb--${variant}`"
    type="button"
    :disabled="disabled"
    @click="emit('click', $event)"
  >
    <slot />
    <span v-if="dot" class="ls-bb__dot" />
    <span v-else-if="count > 0" class="ls-bb__badge">{{ count > max ? `${max}+` : count }}</span>
  </button>
</template>

<style scoped>
.ls-bb {
  position: relative; display: inline-flex; align-items: center; gap: 6px;
  padding: 8px 14px; font-family: inherit; font-size: 13px; font-weight: 600;
  border-radius: 3px; cursor: pointer;
  transition: background .15s ease, color .15s ease, border-color .15s ease;
}
.ls-bb:disabled { opacity: .45; cursor: not-allowed; }
.ls-bb--ghost { background: transparent; color: var(--muted); border: 1px solid var(--border); }
.ls-bb--ghost:hover:not(:disabled) { color: var(--text); border-color: var(--side, var(--core)); }
.ls-bb--second { background: transparent; color: var(--side-text, var(--text)); border: 1px solid var(--side, var(--core)); }
.ls-bb--primary { background: var(--side, var(--core)); color: var(--on-side); border: 1px solid transparent; }
.ls-bb__badge {
  min-width: 18px; height: 18px; padding: 0 5px; box-sizing: border-box;
  display: inline-flex; align-items: center; justify-content: center;
  font-size: 11px; font-weight: 700; border-radius: 999px;
  background: var(--side, var(--core)); color: var(--on-side);
}
.ls-bb__dot { width: 8px; height: 8px; border-radius: 50%; background: var(--side, var(--core)); }
</style>