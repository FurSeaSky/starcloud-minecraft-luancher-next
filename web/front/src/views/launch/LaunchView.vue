<script setup lang="ts">
import { computed, ref } from 'vue'
import PageHeader from '@/components/shell/PageHeader.vue'
import LsCard from '@/components/base/LsCard.vue'
import LsButton from '@/components/base/LsButton.vue'
import LsPill from '@/components/base/LsPill.vue'
import LsBadge from '@/components/base/LsBadge.vue'
import LsList from '@/components/data/LsList.vue'
import LsSelect from '@/components/data/LsSelect.vue'
import LsProgressBar from '@/components/feedback/LsProgressBar.vue'
import LsField from '@/components/base/LsField.vue'
import LsSlider from '@/components/base/LsSlider.vue'
import LsInput from '@/components/base/LsInput.vue'

/**
 * 启动页
 * 信息层级：当前要启动什么 → 启动 → 备选与最近。
 * 数据源接线位置见 apis/launch.ts、apis/version.ts、apis/auth.ts。
 */

/* 示例数据：接通后由 versionApi.status() / authApi.list() 替换 */
const versionOptions = [
  { value: '1.21.4', label: '1.21.4 · 正式版' },
  { value: '1.21.4-forge', label: '1.21.4 · Forge 52.0' },
  { value: '1.20.1', label: '1.20.1 · 正式版' },
  { value: '1.21.4-fabric', label: '1.21.4 · Fabric 0.16' },
]

const selectedVersion = ref('1.21.4')
const selectedOption = computed(() => versionOptions.find((v) => v.value === selectedVersion.value))

const account = ref<{ name: string; kind: string } | null>(null)
const memoryMb = ref(4096)
const jvmArgs = ref('')

const phase = ref<'idle' | 'preparing' | 'launching' | 'running'>('idle')
const percent = ref(0)

const phaseText = computed(() => {
  switch (phase.value) {
    case 'preparing':
      return '正在校验游戏文件'
    case 'launching':
      return '正在启动 Java 进程'
    case 'running':
      return '游戏已启动'
    default:
      return account.value ? '准备就绪' : '请先在设置中登录账号'
  }
})

const canLaunch = computed(() => !!account.value && phase.value === 'idle')

const recent = ref([
  { key: '1.21.4', title: '1.21.4 · 正式版', desc: '上次启动：2 小时前 · 用时 41 秒' },
  { key: '1.20.1', title: '1.20.1 · 正式版', desc: '上次启动：3 天前 · 用时 38 秒' },
])
</script>

<template>
  <div class="page">
    <PageHeader eyebrow="Launch" title="启动游戏" desc="选择版本与账号，校验完成后直接进入游戏。">
      <template #actions>
        <LsButton variant="second" size="sm">打开游戏目录</LsButton>
      </template>
    </PageHeader>

    <div class="page-split">
      <section>
        <LsCard accent="gold" title="当前选择">
          <div class="launch-pick">
            <LsSelect v-model="selectedVersion" :options="versionOptions" placeholder="选择版本" />
            <LsPill :variant="account ? 'gold' : 'ghost'" size="md">
              {{ account ? account.name : '未登录账号' }}
            </LsPill>
          </div>

          <div class="launch-state">
            <LsProgressBar
              :model-value="percent"
              :indeterminate="phase === 'preparing' || phase === 'launching'"
              :show-value="phase !== 'idle'"
            />
            <p class="meta-text">{{ phaseText }}</p>
          </div>

          <div class="launch-actions">
            <LsButton variant="primary" :disabled="!canLaunch" @click="phase = 'preparing'">
              启动 {{ selectedOption?.value ?? '' }}
            </LsButton>
            <LsButton variant="ghost" :disabled="phase === 'idle'" @click="phase = 'idle'">
              取消
            </LsButton>
          </div>
        </LsCard>

        <LsCard title="最近启动">
          <LsList :items="recent" striped>
            <template #right="{ item }">
              <LsButton variant="ghost" size="sm" @click="selectedVersion = String(item.key)">
                选择
              </LsButton>
            </template>
          </LsList>
        </LsCard>
      </section>

      <aside>
        <LsCard title="本次启动">
          <LsField label="内存上限" hint="分配得过高会挤压系统，一般 2 - 4 GB 足够">
            <LsSlider v-model="memoryMb" :min="1024" :max="16384" :step="512" unit=" MB" />
          </LsField>
          <LsField label="附加 JVM 参数" hint="留空使用默认参数" stacked>
            <LsInput v-model="jvmArgs" placeholder="-XX:+UseG1GC …" />
          </LsField>
          <LsField label="客户端类型">
            <LsBadge variant="side">正式版</LsBadge>
          </LsField>
        </LsCard>

        <LsCard title="公告" accent="none">
          <p class="meta-text">
            公告栏接入后在此显示版本更新与维护通知。
          </p>
        </LsCard>
      </aside>
    </div>
  </div>
</template>

<style scoped>
.launch-pick {
  display: flex;
  align-items: center;
  gap: var(--space-regular);
  flex-wrap: wrap;
}

.launch-state {
  display: flex;
  flex-direction: column;
  gap: var(--space-compact);
  margin-top: var(--space-spacious);
}

.launch-actions {
  display: flex;
  align-items: center;
  gap: var(--space-compact);
  margin-top: var(--space-comfortable);
}
</style>
