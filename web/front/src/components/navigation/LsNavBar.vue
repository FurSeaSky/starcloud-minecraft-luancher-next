<script setup lang="ts">
/**
 * LsNavBar · 四边可停靠导航栏
 * 停靠（Dock）到上/右/下/左任一边，布局方向随停靠边变化。
 */
export interface LsNavItem {
  key: string
  label: string
  disabled?: boolean
}

withDefaults(defineProps<{
  /** 停靠边 */
  side?: 'top' | 'right' | 'bottom' | 'left'
  items?: LsNavItem[]
  active?: string | null
}>(), {
  side: 'top',
  items: () => [],
  active: null,
})

const emit = defineEmits<{
  (e: 'update:active', v: string): void
}>()
</script>

<template>
  <nav
    class="ls-nav"
    :class="[`ls-nav--${side}`, side === 'left' || side === 'right' ? 'ls-nav--vertical' : 'ls-nav--horizontal']"
  >
    <div v-if="$slots.brand" class="ls-nav__brand">
      <slot name="brand" />
    </div>
    <ul class="ls-nav__items">
      <li v-for="item in items" :key="item.key">
        <button
          class="ls-nav__item"
          :class="{ 'ls-nav__item--active': item.key === active }"
          :disabled="item.disabled"
          type="button"
          @click="emit('update:active', item.key)"
        >
          <slot name="item" :item="item">{{ item.label }}</slot>
        </button>
      </li>
    </ul>
    <div v-if="$slots.append" class="ls-nav__append">
      <slot name="append" />
    </div>
  </nav>
</template>

<style scoped>
.ls-nav {
  display: flex;
  align-items: center;
  gap: 14px;
  background: var(--card);
  border-color: var(--border);
  transition: background var(--motion-switch-fade, .15s) ease, border-color .35s ease;
}

/* 停靠到四边：布局方向与贴边线 */
.ls-nav--horizontal { flex-direction: row; padding: 10px 16px; }
.ls-nav--vertical   { flex-direction: column; padding: 16px 10px; }

.ls-nav--top    { border-bottom: 1px solid var(--border); }
.ls-nav--bottom { border-top: 1px solid var(--border); }
.ls-nav--left   { border-right: 1px solid var(--border); }
.ls-nav--right  { border-left: 1px solid var(--border); }

.ls-nav--vertical .ls-nav__items { flex-direction: column; }

.ls-nav__brand {
  font-size: 13.5px;
  font-weight: 700;
  color: var(--heading);
  letter-spacing: .02em;
  transition: color .35s ease;
}

.ls-nav__items {
  display: flex;
  align-items: center;
  gap: 4px;
  margin: 0;
  padding: 0;
  list-style: none;
  flex-wrap: wrap;
}

.ls-nav__item {
  font-family: inherit;
  font-size: 13px;
  font-weight: 600;
  padding: 8px 15px;
  border-radius: 3px;
  border: none;
  background: transparent;
  color: var(--muted);
  cursor: pointer;
  white-space: nowrap;
  transition:
    background var(--motion-switch-fade, .15s) ease,
    color var(--motion-switch-fade, .15s) ease,
    opacity .2s ease;
}
.ls-nav__item:hover:not(:disabled) { color: var(--side-text, var(--text)); background: var(--bg-deep); }
.ls-nav__item:disabled { opacity: .4; cursor: not-allowed; }
.ls-nav__item--active {
  background: var(--side, var(--core));
  color: var(--on-side);
}
.ls-nav__item--active:hover:not(:disabled) { background: var(--side, var(--core)); color: var(--on-side); }

.ls-nav__append { margin-left: auto; }
.ls-nav--vertical .ls-nav__append { margin-left: 0; margin-top: auto; }
</style>
