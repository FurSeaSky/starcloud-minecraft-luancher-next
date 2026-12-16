<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsMegaMenu · 超级菜单
 * 顶部导航 + 悬浮面板。
 */
export interface LsMegaMenuItem { key: string; label: string; children?: { key: string; label: string; desc?: string }[] }

withDefaults(defineProps<{
  items?: LsMegaMenuItem[]
  active?: string | null
}>(), { items: () => [], active: null })

const emit = defineEmits<{ (e: 'update:active', v: string): void }>()
const open = ref<string | null>(null)
</script>

<template>
  <nav class="ls-mm">
    <div
      v-for="item in items"
      :key="item.key"
      class="ls-mm__group"
      @mouseenter="open = item.key"
      @mouseleave="open = null"
    >
      <button class="ls-mm__top" type="button">{{ item.label }}</button>
      <div v-if="item.children?.length && open === item.key" class="ls-mm__panel">
        <button
          v-for="c in item.children"
          :key="c.key"
          class="ls-mm__sub"
          type="button"
          @click="emit('update:active', c.key)"
        >
          <span class="ls-mm__sub-label">{{ c.label }}</span>
          <span v-if="c.desc" class="ls-mm__sub-desc">{{ c.desc }}</span>
        </button>
      </div>
    </div>
  </nav>
</template>

<style scoped>
.ls-mm { display: flex; gap: 4px; position: relative; }
.ls-mm__group { position: relative; }
.ls-mm__top { padding: 10px 16px; font-family: inherit; font-size: 13.5px; font-weight: 600; border: none; background: transparent; color: var(--text); cursor: pointer; }
.ls-mm__panel {
  position: absolute; top: 100%; left: 0; min-width: 220px; padding: 8px; display: flex; flex-direction: column; gap: 2px;
  background: var(--card); border: 1px solid var(--border); border-radius: 4px; box-shadow: 0 8px 24px var(--shadow); z-index: 50;
}
.ls-mm__sub { display: flex; flex-direction: column; gap: 2px; padding: 8px 10px; border: none; background: transparent; cursor: pointer; text-align: left; border-radius: 3px; }
.ls-mm__sub:hover { background: var(--bg-deep); }
.ls-mm__sub-label { font-size: 13px; font-weight: 600; color: var(--text); }
.ls-mm__sub-desc { font-size: 12px; color: var(--muted); }
</style>