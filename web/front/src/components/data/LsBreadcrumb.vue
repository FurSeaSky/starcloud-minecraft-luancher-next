<script setup lang="ts">
/**
 * LsBreadcrumb · 面包屑
 * 层级路径导航；带 to 的项渲染为 RouterLink，末项为当前位置。
 */
export interface LsBreadcrumbItem {
  label: string
  to?: string
}

withDefaults(defineProps<{
  items: LsBreadcrumbItem[]
  /** 分隔符（字形，非文案） */
  separator?: string
}>(), { separator: '/' })
</script>

<template>
  <nav class="ls-crumbs" aria-label="breadcrumb">
    <template v-for="(item, i) in items" :key="i">
      <span v-if="i > 0" class="ls-crumbs__sep">{{ separator }}</span>
      <RouterLink
        v-if="item.to && i < items.length - 1"
        :to="item.to"
        class="ls-crumbs__link"
      >{{ item.label }}</RouterLink>
      <span
        v-else
        class="ls-crumbs__cur"
        :aria-current="i === items.length - 1 ? 'page' : undefined"
      >{{ item.label }}</span>
    </template>
  </nav>
</template>

<style scoped>
.ls-crumbs {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 8px;
  font-size: 12.5px;
  margin: 10px 0;
}

.ls-crumbs__sep {
  color: inherit;
  opacity: .5;
}

.ls-crumbs__link {
  color: var(--link, currentColor);
  font-weight: 600;
  text-decoration: none;
  border: none;
  opacity: .85;
  transition: opacity .2s ease;
}
.ls-crumbs__link:hover { opacity: .65; }

.ls-crumbs__cur {
  color: inherit;
  font-weight: 700;
}
</style>
