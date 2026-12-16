<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsDynamicIslandNav · 灵动岛导航
 * 悬浮胶囊：收缩为圆点，点击展开为面板；支持四边停靠。
 */
export interface LsNavItem {
  key: string
  label: string
  disabled?: boolean
}

const props = withDefaults(defineProps<{
  /** 停靠边（屏幕四边居中悬浮） */
  side?: 'top' | 'right' | 'bottom' | 'left'
  items?: LsNavItem[]
  active?: string | null
  /** 悬浮时展开 */
  expandOnHover?: boolean
  /** 距停靠边的间距 */
  offset?: string
}>(), {
  side: 'top',
  items: () => [],
  active: null,
  expandOnHover: false,
  offset: '22px',
})

const emit = defineEmits<{
  (e: 'update:active', v: string): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)

const posStyle = computed(() => {
  switch (props.side) {
    case 'top':    return { top: props.offset, left: '50%', transform: 'translateX(-50%)' }
    case 'bottom': return { bottom: props.offset, left: '50%', transform: 'translateX(-50%)' }
    case 'left':   return { left: props.offset, top: '50%', transform: 'translateY(-50%)' }
    case 'right':  return { right: props.offset, top: '50%', transform: 'translateY(-50%)' }
  }
  return {}
})

function choose(item: LsNavItem) {
  if (item.disabled) return
  emit('update:active', item.key)
  open.value = false
}

function onDocClick(e: MouseEvent) {
  if (root.value && !root.value.contains(e.target as Node)) open.value = false
}
function onKey(e: KeyboardEvent) {
  if (e.key === 'Escape') open.value = false
}
onMounted(() => {
  document.addEventListener('click', onDocClick)
  document.addEventListener('keydown', onKey)
})
onBeforeUnmount(() => {
  document.removeEventListener('click', onDocClick)
  document.removeEventListener('keydown', onKey)
})
</script>

<template>
  <div
    ref="root"
    class="ls-island"
    :class="[`ls-island--${side}`, { 'ls-island--open': open }]"
    :style="posStyle"
    @mouseenter="expandOnHover && (open = true)"
    @mouseleave="expandOnHover && (open = false)"
  >
    <Transition name="ls-island">
      <!-- 收缩态：圆点 -->
      <button
        v-if="!open"
        key="dot"
        class="ls-island__dot"
        type="button"
        aria-label="expand"
        @click.stop="open = true"
      />

      <!-- 展开态：面板 -->
      <div v-else key="panel" class="ls-island__panel" @click.stop>
        <button
          v-for="item in items"
          :key="item.key"
          class="ls-island__item"
          :class="{ 'ls-island__item--active': item.key === active }"
          :disabled="item.disabled"
          type="button"
          @click="choose(item)"
        >
          <slot name="item" :item="item">{{ item.label }}</slot>
        </button>
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-island {
  position: fixed;
  z-index: 1500;
  display: flex;
  align-items: center;
  justify-content: center;
}

.ls-island__dot {
  width: 16px;
  height: 16px;
  border-radius: 999px;
  border: none;
  padding: 0;
  background: var(--side, var(--core));
  cursor: pointer;
  box-shadow: 0 2px 12px var(--shadow), 0 0 0 4px color-mix(in srgb, var(--side, var(--core)) 18%, transparent);
  transition: transform .2s var(--motion-ease, cubic-bezier(.4, 0, .2, 1)), background var(--motion-switch-fade, .15s) ease;
}
.ls-island__dot:hover { transform: scale(1.25); }

.ls-island__panel {
  display: flex;
  align-items: center;
  gap: 4px;
  padding: 6px;
  border-radius: 999px;
  background: var(--side, var(--core));
  box-shadow: 0 8px 30px var(--shadow);
}

/* 垂直停靠：面板纵向排列 */
.ls-island--left .ls-island__panel,
.ls-island--right .ls-island__panel {
  flex-direction: column;
  border-radius: 22px;
}
.ls-island--left .ls-island,
.ls-island--right .ls-island {
  flex-direction: column;
}

.ls-island__item {
  font-family: inherit;
  font-size: 12.5px;
  font-weight: 600;
  letter-spacing: .03em;
  padding: 8px 16px;
  border-radius: 999px;
  border: none;
  background: transparent;
  color: var(--on-side);
  opacity: .82;
  cursor: pointer;
  white-space: nowrap;
  transition: background .18s ease, opacity .2s ease;
}
.ls-island__item:hover:not(:disabled) { opacity: 1; background: rgba(255, 255, 255, .14); }
.ls-island__item:disabled { opacity: .35; cursor: not-allowed; }
.ls-island__item--active {
  background: var(--card);
  color: var(--side-text, var(--text));
  opacity: 1;
}

/* 过渡：圆点 ↔ 面板交叉缩放 */
.ls-island-enter-active,
.ls-island-leave-active {
  transition: opacity .22s ease, transform .22s var(--motion-ease, cubic-bezier(.4, 0, .2, 1));
}
.ls-island-enter-from,
.ls-island-leave-to {
  opacity: 0;
  transform: scale(.55);
}
</style>
