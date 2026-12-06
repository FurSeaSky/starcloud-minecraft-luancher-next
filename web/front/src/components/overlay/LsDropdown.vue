<script setup lang="ts">
import { ref, onBeforeUnmount } from 'vue'

/**
 * LsDropdown · 下拉菜单
 * 触发器 + 菜单项。
 */
export interface LsDropdownItem { key: string | number; label: string; disabled?: boolean; divider?: boolean }

const props = withDefaults(defineProps<{
  items?: LsDropdownItem[]
  placement?: 'bottom-start' | 'bottom-end'
}>(), { items: () => [], placement: 'bottom-start' })

const emit = defineEmits<{ (e: 'select', key: string | number): void }>()
const open = ref(false)

function onDoc(e: MouseEvent) {
  const t = e.target as Node
  if (!root.value?.contains(t)) open.value = false
}
function click(key: string | number, disabled?: boolean) {
  if (disabled) return
  open.value = false
  emit('select', key)
}
const root = ref<HTMLElement | null>(null)
onBeforeUnmount(() => document.removeEventListener('click', onDoc))
document.addEventListener('click', onDoc)
</script>

<template>
  <div ref="root" class="ls-dd">
    <div class="ls-dd__trigger" @click="open = !open"><slot name="trigger" /></div>
    <Transition name="ls-dd">
      <ul v-if="open" class="ls-dd__menu" :class="`ls-dd__menu--${placement}`">
        <template v-for="it in items" :key="it.key">
          <li v-if="it.divider" class="ls-dd__divider" role="separator" />
          <li v-else>
            <button class="ls-dd__item" :disabled="it.disabled" type="button" @click="click(it.key, it.disabled)">
              {{ it.label }}
            </button>
          </li>
        </template>
        <li v-if="$slots.default"><slot /></li>
      </ul>
    </Transition>
  </div>
</template>

<style scoped>
.ls-dd { position: relative; display: inline-block; }
.ls-dd__trigger { cursor: pointer; }
.ls-dd__menu { position: absolute; z-index: 1400; min-width: 160px; margin: 0; padding: 5px; list-style: none; background: var(--card); border: 1px solid var(--border); border-radius: 4px; box-shadow: 0 12px 32px var(--shadow); }
.ls-dd__menu--bottom-start { top: calc(100% + 6px); left: 0; }
.ls-dd__menu--bottom-end { top: calc(100% + 6px); right: 0; }
.ls-dd__divider { height: 1px; margin: 5px 0; background: var(--border); }
.ls-dd__item { display: block; width: 100%; padding: 8px 12px; font-size: 13px; color: var(--text); background: transparent; border: none; border-radius: 3px; cursor: pointer; text-align: left; font-family: inherit; }
.ls-dd__item:hover:not(:disabled) { background: var(--bg-deep); }
.ls-dd__item:disabled { opacity: .4; cursor: not-allowed; }
.ls-dd-enter-active, .ls-dd-leave-active { transition: opacity .15s ease, transform .15s ease; }
.ls-dd-enter-from, .ls-dd-leave-to { opacity: 0; transform: translateY(-4px); }
</style>