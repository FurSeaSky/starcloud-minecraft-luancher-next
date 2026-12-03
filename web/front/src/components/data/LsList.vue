<script setup lang="ts">
/**
 * LsList · 列表
 * 展示型列表；行内容可经 #item 覆写，行尾可经 #right 附加。
 */
export interface LsListItem {
  key: string | number
  title: string
  desc?: string
  disabled?: boolean
}

withDefaults(defineProps<{
  items?: LsListItem[]
  /** 斑马纹 */
  striped?: boolean
}>(), { items: () => [], striped: false })
</script>

<template>
  <ul class="ls-list" :class="{ 'ls-list--striped': striped }">
    <li
      v-for="item in items"
      :key="item.key"
      class="ls-list__row"
      :class="{ 'ls-list__row--disabled': item.disabled }"
    >
      <slot name="item" :item="item">
        <div class="ls-list__main">
          <p class="ls-list__title">{{ item.title }}</p>
          <p v-if="item.desc" class="ls-list__desc">{{ item.desc }}</p>
        </div>
      </slot>
      <div v-if="$slots.right" class="ls-list__right">
        <slot name="right" :item="item" />
      </div>
    </li>
    <li v-if="!items.length && $slots.empty" class="ls-list__empty">
      <slot name="empty" />
    </li>
  </ul>
</template>

<style scoped>
.ls-list {
  list-style: none;
  margin: 10px 0;
  padding: 0;
  background: var(--card);
  border: 1px solid var(--border);
  border-radius: 4px;
  overflow: hidden;
  transition: background var(--motion-switch-fade, .15s) ease, border-color .35s ease;
}

.ls-list__row {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 16px;
}
.ls-list--striped .ls-list__row:nth-child(odd) { background: var(--bg-deep); }
.ls-list__row + .ls-list__row { border-top: 1px solid var(--border); }
.ls-list__row--disabled { opacity: .45; pointer-events: none; }

.ls-list__main { flex: 1; min-width: 0; }
.ls-list__title {
  margin: 0;
  font-size: 13.5px;
  font-weight: 600;
  color: var(--text);
  transition: color .35s ease;
}
.ls-list__desc {
  margin: 2px 0 0;
  font-size: 12px;
  line-height: 1.6;
  color: var(--muted);
  transition: color .35s ease;
}
.ls-list__right { flex-shrink: 0; }
.ls-list__empty { padding: 18px 16px; font-size: 12.5px; color: var(--muted); }
</style>
