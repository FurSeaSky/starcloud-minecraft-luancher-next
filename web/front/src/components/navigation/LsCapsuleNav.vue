<script setup lang="ts">
/**
 * LsCapsuleNav · 胶囊导航栏
 * 胶囊外形（999px 圆角）的横向导航；选中项为实底胶囊，强调继承 --side。
 */
export interface LsNavItem {
  key: string
  label: string
  disabled?: boolean
}

withDefaults(defineProps<{
  items?: LsNavItem[]
  active?: string | null
}>(), {
  items: () => [],
  active: null,
})

const emit = defineEmits<{
  (e: 'update:active', v: string): void
}>()
</script>

<template>
  <nav class="ls-capsule" aria-label="capsule nav">
    <span v-if="$slots.brand" class="ls-capsule__brand">
      <slot name="brand" />
    </span>
    <button
      v-for="item in items"
      :key="item.key"
      class="ls-capsule__item"
      :class="{ 'ls-capsule__item--active': item.key === active }"
      :disabled="item.disabled"
      type="button"
      @click="emit('update:active', item.key)"
    >
      <slot name="item" :item="item">{{ item.label }}</slot>
    </button>
  </nav>
</template>

<style scoped>
.ls-capsule {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  padding: 4px;
  border-radius: 999px;
  background: var(--card);
  border: 1px solid var(--border);
  box-shadow: 0 2px 10px var(--shadow);
  transition: background var(--motion-switch-fade, .15s) ease, border-color .35s ease;
}

.ls-capsule__brand {
  padding: 0 14px 0 10px;
  font-size: 12.5px;
  font-weight: 700;
  color: var(--heading);
  border-right: 1px solid var(--border);
  margin-right: 2px;
  transition: color .35s ease, border-color .35s ease;
}

.ls-capsule__item {
  font-family: inherit;
  font-size: 12.5px;
  font-weight: 600;
  letter-spacing: .03em;
  padding: 8px 18px;
  border-radius: 999px;
  border: none;
  background: transparent;
  color: var(--muted);
  cursor: pointer;
  white-space: nowrap;
  transition:
    background var(--motion-switch-fade, .15s) ease,
    color var(--motion-switch-fade, .15s) ease,
    opacity .2s ease,
    box-shadow .2s ease;
}
.ls-capsule__item:hover:not(:disabled) { color: var(--side-text, var(--text)); }
.ls-capsule__item:disabled { opacity: .4; cursor: not-allowed; }
.ls-capsule__item--active {
  background: var(--side, var(--core));
  color: var(--on-side);
  box-shadow: 0 1px 6px var(--shadow);
}
</style>
