<script setup lang="ts">
import { computed, defineAsyncComponent, ref } from 'vue'
import type { Component } from 'vue'
import { useRoute } from 'vue-router'
import * as components from '@/components'
import { DEMO_LIST, DEMO_GROUPS, sectionLoader } from './registry'
import DemoSwitches from './DemoSwitches.vue'
import LsState from '@/components/base/LsState.vue'
import LsText from '@/components/base/LsText.vue'
import LsBadge from '@/components/base/LsBadge.vue'
import LsTree from '@/components/data/LsTree.vue'
import type { LsTreeNode } from '@/components/data/LsTree.vue'
import './sections/section.css'

/**
 * DemoPage · 组件演示分页
 * 左侧目录（自家 LsTree）+ 右侧演示内容；根容器为 LsState 状态容器。
 */
const route = useRoute()

const side = ref<'speak' | 'hold'>('speak')

const meta = computed(() => DEMO_LIST.find(m => m.name === route.params.name))

/* 未提供独立 section 文件时，回退为直接渲染对应组件（默认状态） */
const componentMap = components as unknown as Record<string, Component>

function resolveComponentName(name: string): string {
  const body = name.replace(/^ls-/, '')
  const pascal = body
    .split('-')
    .map(s => s.charAt(0).toUpperCase() + s.slice(1))
    .join('')
  return `Ls${pascal}`
}

const isGeneric = computed(() => (meta.value ? !sectionLoader(meta.value.name) : false))

const section = computed<Component | null>(() => {
  if (!meta.value) return null
  const loader = sectionLoader(meta.value.name)
  if (loader) return defineAsyncComponent(loader as never)
  return componentMap[resolveComponentName(meta.value.name)] ?? null
})

/* 目录树数据：分组 → 组件 */
const catalog = ref<LsTreeNode[]>(
  DEMO_GROUPS.map(g => ({
    key: `group-${g.key}`,
    label: g.zh,
    children: DEMO_LIST.filter(m => m.group === g.key).map(m => ({
      key: m.name,
      label: `${m.zh} ${m.en}`,
    })),
  })),
)
</script>

<template>
  <LsState :side="side" class="demo-page">
    <div class="demo-page__layout">
      <aside class="demo-page__aside">
        <LsText variant="label">目录</LsText>
        <LsTree
          :data="catalog"
          :selected-key="(route.params.name as string) ?? null"
          :default-expanded-keys="catalog.map(n => n.key)"
          @select="(n) => n.key.startsWith('group-') || $router.push(`/developer/demo/${n.key}`)"
        >
          <template #item="{ node }">
            <span class="demo-page__tree-label" :class="{ 'demo-page__tree-label--group': node.key.startsWith('group-') }">
              {{ node.label }}
            </span>
          </template>
        </LsTree>
        <RouterLink :to="{ name: 'developer-demo' }" class="demo-page__back">← 总览</RouterLink>
      </aside>

      <main class="demo-page__main">
        <DemoSwitches v-model:side="side" class="demo-page__switches" />
        <template v-if="meta">
          <div class="demo-page__head">
            <LsText variant="h1">{{ meta.zh }}</LsText>
            <LsBadge variant="ghost">{{ meta.en }}</LsBadge>
          </div>
          <p v-if="isGeneric" class="demo-page__note">默认状态渲染；需要插槽或事件驱动的组件此处可能显示为空。</p>
          <component :is="section" v-if="section" />
        </template>
        <LsText v-else variant="body">未找到该组件的演示。</LsText>
      </main>
    </div>
  </LsState>
</template>

<style scoped>
.demo-page {
  min-height: 100%;
  transition: background .35s ease, color .35s ease;
}

.demo-page__layout {
  display: flex;
  gap: 0;
  align-items: flex-start;
  min-height: 100%;
}

.demo-page__aside {
  flex: 0 0 15rem;
  position: sticky;
  top: 0;
  align-self: flex-start;
  max-height: 100%;
  overflow-y: auto;
  padding: var(--space-section) var(--space-comfortable) var(--space-section) var(--space-spacious);
  border-right: 1px solid var(--border);
  box-sizing: border-box;
  /* 保留滚动能力，隐藏突兀的原生滚动条 */
  scrollbar-width: none;
}
.demo-page__aside::-webkit-scrollbar {
  width: 0;
  height: 0;
}

.demo-page__tree-label { font-size: 13px; }
.demo-page__tree-label--group {
  font-size: 11px;
  font-weight: 700;
  letter-spacing: .12em;
  text-transform: uppercase;
  color: var(--muted);
}

.demo-page__back {
  display: inline-block;
  margin-top: 14px;
  font-size: 12px;
}

.demo-page__main {
  flex: 1;
  min-width: 0;
  padding: var(--space-section) var(--space-page) var(--space-page);
  max-width: var(--page-max);
  box-sizing: border-box;
}

.demo-page__switches { margin-bottom: var(--space-regular); }

.demo-page__head {
  display: flex;
  align-items: baseline;
  gap: 12px;
  margin-bottom: 8px;
}

.demo-page__note {
  font-size: 12px;
  color: var(--muted);
  margin: 0 0 14px;
}

@media (max-width: 860px) {
  .demo-page__layout { flex-direction: column; }
  .demo-page__aside {
    position: static;
    flex: none;
    width: 100%;
    max-height: none;
    border-right: none;
    border-bottom: 1px solid var(--border);
    max-height: none;
    padding: var(--space-comfortable) var(--space-spacious);
  }
  .demo-page__main { padding: var(--space-comfortable) var(--space-spacious) var(--space-section); }
}
</style>