<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import PageHeader from '@/components/shell/PageHeader.vue'
import AppMark from '@/components/shell/AppMark.vue'
import LsCard from '@/components/base/LsCard.vue'
import LsButton from '@/components/base/LsButton.vue'
import LsBadge from '@/components/base/LsBadge.vue'
import LsText from '@/components/base/LsText.vue'
import LsList from '@/components/data/LsList.vue'
import LsBondBar from '@/components/feedback/LsBondBar.vue'
import { appApi } from '@/apis'
import { apiErrorText } from '@/apis/invoke'
import type { AppRuntimeInfo } from '@/apis/types'

/**
 * 关于页
 * 版本与环境信息从 appApi.runtime() 读，取不到就如实显示未连接，不编默认值。
 */

const runtime = ref<AppRuntimeInfo | null>(null)
const runtimeError = ref('')

onMounted(async () => {
  try {
    runtime.value = await appApi.runtime()
  } catch (error) {
    runtimeError.value = apiErrorText(error)
  }
})

const envRows = computed(() => [
  { key: 'version', title: '客户端版本', desc: runtime.value?.version ?? (runtimeError.value || '读取中') },
  { key: 'platform', title: '运行平台', desc: runtime.value ? `${runtime.value.platform} · ${runtime.value.arch}` : '—' },
  { key: 'java', title: '内置运行时', desc: runtime.value?.javaVersion ?? '—' },
])

const links = [
  { key: 'home', title: '项目主页', desc: '源码、议题与发布记录' },
  { key: 'license', title: '开源许可', desc: '第三方组件与许可声明' },
  { key: 'log', title: '打开日志目录', desc: '反馈问题前请附上最近一次日志' },
]
</script>

<template>
  <div class="page">
    <PageHeader eyebrow="About" title="关于" desc="Starcloud 启动器 · 一个克制、可预期的 Minecraft 客户端外壳。" />

    <div class="page-split">
      <section>
        <LsCard accent="gold">
          <div class="about-brand">
            <AppMark size="3.25rem" class="about-brand__mark" />
            <div class="about-brand__text">
              <LsText variant="h2">Starcloud</LsText>
              <LsText variant="body">
                以 Kotlin/Java 核心 + Krema 桌面壳构成，界面层只负责呈现与交互。
              </LsText>
            </div>
            <LsBadge variant="gold">v{{ runtime?.version ?? '—' }}</LsBadge>
          </div>
        </LsCard>

        <LsCard title="环境">
          <LsList :items="envRows" striped />
          <p v-if="runtimeError" class="meta-text">{{ runtimeError }}</p>
        </LsCard>

        <LsCard title="相关链接">
          <LsList :items="links">
            <template #right>
              <LsButton variant="ghost" size="sm">打开</LsButton>
            </template>
          </LsList>
        </LsCard>
      </section>

      <aside>
        <LsCard title="致谢" :accent="'none'">
          <LsBondBar :height="'26px'" />
          <p class="meta-text about-thanks">
            组件库、主题与动效规范来自 LightStone；版本数据来自 Mojang 与 BMCLAPI。
          </p>
        </LsCard>
      </aside>
    </div>
  </div>
</template>

<style scoped>
.about-brand {
  display: flex;
  align-items: center;
  gap: var(--space-comfortable);
  flex-wrap: wrap;
}

.about-brand__mark { color: var(--heading); }

.about-brand__text {
  display: flex;
  flex-direction: column;
  gap: var(--space-tight);
  min-width: 0;
  flex: 1;
}

.about-thanks { margin-top: var(--space-regular); }
</style>
