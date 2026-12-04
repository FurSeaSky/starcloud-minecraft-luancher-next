<script setup lang="ts">
/**
 * PageHeader · 页面标题区
 * 一级目的地共用：标题 + 一句定位 + 右侧操作。
 * 页面动作只出现在这里或工具栏，TopBar 不承载页面动作。
 */
withDefaults(defineProps<{
  eyebrow?: string
  title: string
  desc?: string
}>(), { eyebrow: '', desc: '' })
</script>

<template>
  <header class="page-head">
    <div class="page-head__text">
      <span v-if="eyebrow" class="page-head__eyebrow">{{ eyebrow }}</span>
      <h1 class="page-head__title">{{ title }}</h1>
      <p v-if="desc" class="page-head__desc">{{ desc }}</p>
    </div>
    <div v-if="$slots.actions" class="page-head__actions">
      <slot name="actions" />
    </div>
  </header>
</template>

<style scoped>
.page-head {
  display: flex;
  align-items: flex-end;
  justify-content: space-between;
  gap: var(--space-comfortable);
  flex-wrap: wrap;
  margin-bottom: var(--space-comfortable);
  padding-bottom: var(--space-regular);
  border-bottom: 1px solid var(--border);
}

.page-head__text {
  display: flex;
  flex-direction: column;
  gap: var(--space-tight);
  min-width: 0;
}

.page-head__eyebrow {
  font-size: var(--text-caption);
  font-weight: 600;
  letter-spacing: .18em;
  text-transform: uppercase;
  color: var(--muted);
}

.page-head__title {
  margin: 0;
  font-size: var(--text-page);
  line-height: 1.3;
  font-weight: 700;
  color: var(--heading);
}

.page-head__desc {
  margin: 0;
  max-width: 46ch;
  font-size: var(--text-body);
  line-height: 1.7;
  color: var(--muted);
}

.page-head__actions {
  display: flex;
  align-items: center;
  gap: var(--space-compact);
  flex-wrap: wrap;
}
</style>
