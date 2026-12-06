<script setup lang="ts">
/**
 * LsActionSheet · 底部动作面板
 * 移动端操作选择。
 */
export interface LsActionItem { key: string | number; label: string; icon?: string; danger?: boolean }

withDefaults(defineProps<{
  open?: boolean
  title?: string
  items?: LsActionItem[]
}>(), { open: false, title: '', items: () => [] })

const emit = defineEmits<{ (e: 'update:open', v: boolean): void; (e: 'select', key: string | number): void }>()
function close() { emit('update:open', false) }
</script>

<template>
  <Teleport to="body">
    <Transition name="ls-as">
      <div v-if="open" class="ls-as-mask" @click.self="close">
        <div class="ls-as">
          <div class="ls-as__grip" />
          <h4 v-if="title" class="ls-as__title">{{ title }}</h4>
          <div class="ls-as__grid">
            <button
              v-for="it in items"
              :key="it.key"
              class="ls-as__item"
              :class="{ 'ls-as__item--danger': it.danger }"
              type="button"
              @click="emit('select', it.key); close()"
            >
              <span class="ls-as__icon">{{ it.icon }}</span>
              <span class="ls-as__label">{{ it.label }}</span>
            </button>
          </div>
          <button class="ls-as__cancel" type="button" @click="close">取消</button>
        </div>
      </div>
    </Transition>
  </Teleport>
</template>

<style scoped>
.ls-as-mask { position: fixed; inset: 0; z-index: 2200; background: rgba(20, 20, 26, .45); display: flex; align-items: flex-end; justify-content: center; }
.ls-as { width: 100%; max-width: 560px; padding: 10px 14px calc(10px + env(safe-area-inset-bottom)); background: var(--card); border-radius: 12px 12px 0 0; border: 1px solid var(--border); }
.ls-as__grip { width: 36px; height: 4px; margin: 0 auto 10px; border-radius: 2px; background: var(--border); }
.ls-as__title { margin: 0 0 12px; text-align: center; font-size: 14px; color: var(--heading); }
.ls-as__grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 10px; }
.ls-as__item { display: flex; flex-direction: column; align-items: center; gap: 6px; padding: 12px 4px; border: none; background: transparent; cursor: pointer; border-radius: 4px; font-family: inherit; }
.ls-as__item:hover { background: var(--bg-deep); }
.ls-as__item--danger .ls-as__icon, .ls-as__item--danger .ls-as__label { color: #dc2626; }
.ls-as__icon { font-size: 22px; }
.ls-as__label { font-size: 12px; color: var(--text); }
.ls-as__cancel { width: 100%; padding: 13px; margin-top: 10px; font-family: inherit; font-size: 14px; color: var(--muted); background: var(--bg-deep); border: none; border-radius: 4px; cursor: pointer; }
.ls-as-enter-active, .ls-as-leave-active { transition: opacity .2s ease; }
.ls-as-enter-from, .ls-as-leave-to { opacity: 0; }
</style>