<script setup lang="ts">
import { ref, onBeforeUnmount } from 'vue'

/**
 * LsContextMenu · 右键菜单
 * 右键弹出操作。
 */
export interface LsContextItem { key: string | number; label: string; disabled?: boolean; divider?: boolean }

const props = withDefaults(defineProps<{
  items?: LsContextItem[]
}>(), { items: () => [] })

const emit = defineEmits<{ (e: 'select', key: string | number): void }>()
const visible = ref(false)
const x = ref(0)
const y = ref(0)
const root = ref<HTMLElement | null>(null)

function show(e: MouseEvent) {
  e.preventDefault()
  visible.value = true
  x.value = e.clientX
  y.value = e.clientY
}
function onDoc(e: MouseEvent) {
  if (!root.value?.contains(e.target as Node)) visible.value = false
}
function click(key: string | number, disabled?: boolean) {
  if (disabled) return
  visible.value = false
  emit('select', key)
}
onBeforeUnmount(() => document.removeEventListener('click', onDoc))
document.addEventListener('click', onDoc)
</script>

<template>
  <div ref="root" @contextmenu="show">
    <slot />
    <Teleport to="body">
      <Transition name="ls-cm">
        <ul v-if="visible" class="ls-cm" :style="{ left: `${x}px`, top: `${y}px` }">
          <template v-for="it in items" :key="it.key">
            <li v-if="it.divider" class="ls-cm__divider" role="separator" />
            <li v-else>
              <button class="ls-cm__item" :disabled="it.disabled" type="button" @click="click(it.key, it.disabled)">
                {{ it.label }}
              </button>
            </li>
          </template>
        </ul>
      </Transition>
    </Teleport>
  </div>
</template>

<style scoped>
.ls-cm { position: fixed; z-index: 1800; min-width: 160px; margin: 0; padding: 5px; list-style: none; background: var(--card); border: 1px solid var(--border); border-radius: 4px; box-shadow: 0 12px 32px var(--shadow); }
.ls-cm__divider { height: 1px; margin: 5px 0; background: var(--border); }
.ls-cm__item { display: block; width: 100%; padding: 8px 12px; font-size: 13px; color: var(--text); background: transparent; border: none; border-radius: 3px; cursor: pointer; text-align: left; font-family: inherit; }
.ls-cm__item:hover:not(:disabled) { background: var(--bg-deep); }
.ls-cm__item:disabled { opacity: .4; cursor: not-allowed; }
.ls-cm-enter-active, .ls-cm-leave-active { transition: opacity .12s ease; }
.ls-cm-enter-from, .ls-cm-leave-to { opacity: 0; }
</style>