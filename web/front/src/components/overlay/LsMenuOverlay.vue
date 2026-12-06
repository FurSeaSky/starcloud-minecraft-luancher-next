<script setup lang="ts">
/**
 * LsMenuOverlay · 底部菜单
 * 移动端菜单遮罩。
 */
export interface LsMenuOverlayItem { key: string | number; label: string; icon?: string; danger?: boolean }

withDefaults(defineProps<{
  open?: boolean
  title?: string
  items?: LsMenuOverlayItem[]
}>(), { open: false, title: '', items: () => [] })

const emit = defineEmits<{ (e: 'update:open', v: boolean): void; (e: 'select', key: string | number): void }>()
function close() { emit('update:open', false) }
</script>

<template>
  <Teleport to="body">
    <Transition name="ls-mo">
      <div v-if="open" class="ls-mo-mask" @click.self="close">
        <div class="ls-mo">
          <div class="ls-mo__grip" />
          <h4 v-if="title" class="ls-mo__title">{{ title }}</h4>
          <button
            v-for="it in items"
            :key="it.key"
            class="ls-mo__item"
            :class="{ 'ls-mo__item--danger': it.danger }"
            type="button"
            @click="emit('select', it.key); close()"
          >
            <span v-if="it.icon" class="ls-mo__icon">{{ it.icon }}</span>
            {{ it.label }}
          </button>
          <button class="ls-mo__cancel" type="button" @click="close">取消</button>
        </div>
      </div>
    </Transition>
  </Teleport>
</template>

<style scoped>
.ls-mo-mask { position: fixed; inset: 0; z-index: 2200; background: rgba(20, 20, 26, .45); display: flex; align-items: flex-end; justify-content: center; }
.ls-mo { width: 100%; max-width: 560px; padding: 10px 14px calc(10px + env(safe-area-inset-bottom)); background: var(--card); border-radius: 12px 12px 0 0; border: 1px solid var(--border); }
.ls-mo__grip { width: 36px; height: 4px; margin: 0 auto 10px; border-radius: 2px; background: var(--border); }
.ls-mo__title { margin: 0 0 8px; text-align: center; font-size: 14px; color: var(--heading); }
.ls-mo__item { display: flex; align-items: center; justify-content: center; gap: 8px; width: 100%; padding: 13px; margin-bottom: 6px; font-family: inherit; font-size: 14px; color: var(--text); background: var(--bg-deep); border: none; border-radius: 4px; cursor: pointer; }
.ls-mo__item--danger { color: #dc2626; }
.ls-mo__cancel { width: 100%; padding: 13px; margin-top: 4px; font-family: inherit; font-size: 14px; color: var(--muted); background: var(--bg-deep); border: none; border-radius: 4px; cursor: pointer; }
.ls-mo-enter-active, .ls-mo-leave-active { transition: opacity .2s ease; }
.ls-mo-enter-from, .ls-mo-leave-to { opacity: 0; }
</style>