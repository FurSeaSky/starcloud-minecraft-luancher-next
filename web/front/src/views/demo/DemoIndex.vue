<script setup lang="ts">
import { DEMO_LIST, DEMO_GROUPS } from './registry'
import LsState from '@/components/base/LsState.vue'
import LsCard from '@/components/base/LsCard.vue'
import LsBadge from '@/components/base/LsBadge.vue'
import LsText from '@/components/base/LsText.vue'
import LsBondBar from '@/components/feedback/LsBondBar.vue'

/**
 * DemoIndex · 组件总览
 */
</script>

<template>
  <LsState side="speak" class="demo-index">
    <div class="demo-index__inner">
      <LsText variant="label">LightStone · 荧石组件库</LsText>
      <LsText variant="h1">组件总览</LsText>
      <LsText variant="body">
        基于「倾诉 ↔ 包容」双侧状态模型与亮暗正交主题的 Ls 组件库。共 {{ DEMO_LIST.length }} 个组件，点击卡片查看演示。
      </LsText>

      <LsBondBar :height="'26px'" style="max-width: 480px" />

      <div v-for="group in DEMO_GROUPS" :key="group.key" class="demo-index__group">
        <LsText variant="h3">{{ group.zh }}</LsText>
        <div class="demo-index__grid">
          <RouterLink
            v-for="meta in DEMO_LIST.filter(m => m.group === group.key)"
            :key="meta.name"
            :to="`/developer/demo/${meta.name}`"
            class="demo-index__cell"
          >
            <LsCard :accent="'side'" class="demo-index__card">
              <template #header>
                <span class="demo-index__card-head">
                  <LsText variant="h2">{{ meta.zh }}</LsText>
                  <LsBadge variant="ghost">{{ meta.en }}</LsBadge>
                </span>
              </template>
              <code class="demo-index__code">&lt;{{ meta.en.replace(/ /g, '') }} /&gt;</code>
            </LsCard>
          </RouterLink>
        </div>
      </div>
    </div>
  </LsState>
</template>

<style scoped>
.demo-index {
  min-height: 100%;
  padding: var(--space-section) var(--space-page);
  transition: background .35s ease, color .35s ease;
}
.demo-index__inner { max-width: var(--page-max); margin: 0 auto; }

.demo-index__group { margin-top: var(--space-spacious); }

.demo-index__grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(14rem, 1fr));
  gap: var(--space-regular);
}

.demo-index__cell { text-decoration: none; border: none; }

.demo-index__card { margin: 0; transition: transform .18s ease, box-shadow .2s ease; }
.demo-index__cell:hover .demo-index__card {
  transform: translateY(-2px);
  box-shadow: 0 6px 18px var(--shadow);
}

.demo-index__card-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 8px;
}

.demo-index__code {
  font-size: 11.5px;
  color: var(--muted);
  transition: color .35s ease;
}
</style>
