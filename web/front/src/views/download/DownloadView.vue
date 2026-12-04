<script setup lang="ts">
import { computed, ref } from 'vue'
import PageHeader from '@/components/shell/PageHeader.vue'
import LsCard from '@/components/base/LsCard.vue'
import LsButton from '@/components/base/LsButton.vue'
import LsBadge from '@/components/base/LsBadge.vue'
import LsPillButton from '@/components/base/LsPillButton.vue'
import LsList from '@/components/data/LsList.vue'
import LsProgressBar from '@/components/feedback/LsProgressBar.vue'
import type { DownloadKind, TaskState } from '@/apis/types'

/**
 * 下载页
 * 上半是「选什么」，下半是「正在下载什么」。任务状态由 apis/download.ts 推送。
 */

const kinds: Array<{ key: DownloadKind; label: string }> = [
  { key: 'version', label: '游戏版本' },
  { key: 'resourcepack', label: '资源包' },
  { key: 'modpack', label: '整合包' },
]

const kind = ref<DownloadKind>('version')

/* 示例数据：接通后由 versionApi.list() / downloadApi.list() 替换 */
const catalog = computed(() => [
  { key: '1.21.4', title: '1.21.4 正式版', desc: '发布于 2025-10-30 · 客户端 + 资源索引' },
  { key: '1.21.4-forge', title: '1.21.4 Forge 52.0', desc: '加载器 · 需先安装 1.21.4' },
  { key: '1.20.1', title: '1.20.1 正式版', desc: '发布于 2024-10-09 · 长期稳定版本' },
  { key: '1.21.4-fabric', title: '1.21.4 Fabric 0.16', desc: '加载器 · 需先安装 1.21.4' },
])

interface DemoTask {
  id: string
  label: string
  state: TaskState
  percent: number
  stage: string
}

const tasks = ref<DemoTask[]>([
  { id: 't1', label: '1.21.4 正式版', state: 'running', percent: 64, stage: '资源索引 128 / 200' },
  { id: 't2', label: 'Fabric 0.16', state: 'queued', percent: 0, stage: '排队中' },
])

const stateText: Record<TaskState, string> = {
  queued: '排队',
  running: '下载中',
  paused: '已暂停',
  failed: '失败',
  done: '完成',
  cancelled: '已取消',
}

const stateVariant = {
  queued: 'ghost',
  running: 'side',
  paused: 'warning',
  failed: 'error',
  done: 'success',
  cancelled: 'ghost',
} as const

const activeCount = computed(() => tasks.value.filter((t) => t.state === 'running' || t.state === 'queued').length)
</script>

<template>
  <div class="page">
    <PageHeader eyebrow="Download" title="下载" desc="安装游戏版本、资源包与整合包；任务在后台继续。">
      <template #actions>
        <LsButton variant="second" size="sm">清理已完成</LsButton>
        <LsButton variant="ghost" size="sm">下载镜像设置</LsButton>
      </template>
    </PageHeader>

    <LsCard title="可下载内容">
      <div class="download-kinds">
        <LsPillButton
          v-for="item in kinds"
          :key="item.key"
          :variant="kind === item.key ? 'solid' : 'ghost'"
          :active="kind === item.key"
          @click="kind = item.key"
        >
          {{ item.label }}
        </LsPillButton>
      </div>

      <LsList :items="catalog">
        <template #right="{ item }">
          <LsButton variant="second" size="sm" @click="tasks.push({
            id: String(item.key),
            label: item.title,
            state: 'queued',
            percent: 0,
            stage: '排队中',
          })">
            加入队列
          </LsButton>
        </template>
      </LsList>
    </LsCard>

    <LsCard title="下载队列" :accent="activeCount ? 'gold' : 'none'">
      <template #header>
        <div class="download-head">
          <h2 class="download-head__title">下载队列</h2>
          <LsBadge :variant="activeCount ? 'gold' : 'ghost'">
            {{ activeCount ? `${activeCount} 个进行中` : '空闲' }}
          </LsBadge>
        </div>
      </template>

      <!-- 队列行自带进度与操作，LsList 的 title/desc 结构不适用，这里按行排版 -->
      <ul v-if="tasks.length" class="download-queue">
        <li v-for="task in tasks" :key="task.id" class="download-row">
          <div class="download-row__head">
            <span class="download-row__label">{{ task.label }}</span>
            <LsBadge :variant="stateVariant[task.state]">{{ stateText[task.state] }}</LsBadge>
          </div>
          <LsProgressBar :model-value="task.percent" :mode="task.state === 'running' ? 'stutter' : 'normal'" />
          <div class="download-row__foot">
            <span class="meta-text">{{ task.stage }}</span>
            <div class="download-row__actions">
              <LsButton
                v-if="task.state === 'running'"
                variant="ghost"
                size="sm"
                @click="task.state = 'paused'"
              >暂停</LsButton>
              <LsButton
                v-else-if="task.state === 'paused'"
                variant="ghost"
                size="sm"
                @click="task.state = 'running'"
              >继续</LsButton>
              <LsButton variant="ghost" size="sm" @click="task.state = 'cancelled'">取消</LsButton>
            </div>
          </div>
        </li>
      </ul>
      <p v-else class="meta-text">队列为空。从上方选择内容加入下载。</p>
    </LsCard>
  </div>
</template>

<style scoped>
.download-kinds {
  display: flex;
  gap: var(--space-compact);
  flex-wrap: wrap;
  margin-bottom: var(--space-regular);
}

.download-head {
  display: flex;
  align-items: center;
  gap: var(--space-compact);
}

.download-head__title {
  margin: 0;
  font-size: var(--text-title);
  font-weight: 600;
  color: var(--heading);
}

.download-queue {
  list-style: none;
  margin: var(--space-regular) 0 0;
  padding: 0;
  border: 1px solid var(--border);
  border-radius: var(--radius-small);
  overflow: hidden;
}

.download-row {
  display: flex;
  flex-direction: column;
  gap: var(--space-compact);
  padding: var(--space-regular) var(--space-comfortable);
}
.download-row + .download-row { border-top: 1px solid var(--border); }

.download-row__head {
  display: flex;
  align-items: center;
  gap: var(--space-compact);
}

.download-row__foot {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: var(--space-compact);
  flex-wrap: wrap;
}

.download-row__actions {
  display: flex;
  gap: var(--space-tight);
}

.download-row__label {
  font-size: var(--text-row);
  font-weight: 600;
  color: var(--heading);
}
</style>
