<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import PageHeader from '@/components/shell/PageHeader.vue'
import LsCard from '@/components/base/LsCard.vue'
import LsButton from '@/components/base/LsButton.vue'
import LsBadge from '@/components/base/LsBadge.vue'
import LsInput from '@/components/base/LsInput.vue'
import LsField from '@/components/base/LsField.vue'
import LsList from '@/components/data/LsList.vue'
import LsPillButton from '@/components/base/LsPillButton.vue'
import { LsMessage } from '@/components/feedback/message'
import { devApi, apiErrorText } from '@/apis'
import { useDevMode } from '@/composables/useDevMode'

/**
 * 开发者选项
 * 只对解锁者可见：命令探针、路径速查、组件演示入口。
 * 所有调用都是「当下真实发生」的，不做假的成功提示。
 */
const router = useRouter()
const { lock } = useDevMode()

const commands = ref<string[]>([])
const commandError = ref('')
const probe = ref('versions.list')
const probeArgs = ref('{}')
const probeResult = ref('')
const probePending = ref(false)

onMounted(async () => {
  try {
    commands.value = await devApi.commands()
  } catch (error) {
    commandError.value = apiErrorText(error)
  }
})

async function runProbe() {
  probePending.value = true
  probeResult.value = ''
  try {
    let args: Record<string, unknown> = {}
    if (probeArgs.value.trim()) args = JSON.parse(probeArgs.value)
    const result = await devApi.probe(probe.value, args)
    probeResult.value = JSON.stringify(result, null, 2)
  } catch (error) {
    probeResult.value = apiErrorText(error)
  } finally {
    probePending.value = false
  }
}

async function reveal(kind: 'data' | 'logs' | 'cache' | 'game') {
  try {
    const { path } = await devApi.revealPath(kind)
    LsMessage.info({ title: '已定位', content: path })
  } catch (error) {
    LsMessage.error({ title: '定位失败', content: apiErrorText(error) })
  }
}

function relock() {
  lock()
  router.push({ name: 'launch' })
}
</script>

<template>
  <div class="page">
    <PageHeader eyebrow="Developer" title="开发者选项" desc="仅本次会话有效；重开窗口后需重新解锁。">
      <template #actions>
        <LsButton variant="ghost" size="sm" @click="relock">重新锁定</LsButton>
      </template>
    </PageHeader>

    <LsCard title="组件演示" accent="gold">
      <div class="dev-row">
        <p class="meta-text">组件库的完整演示与主题/状态切换器集中在此，便于目视核对。</p>
        <LsButton variant="primary" size="sm" @click="router.push({ name: 'developer-demo' })">
          打开演示
        </LsButton>
      </div>
    </LsCard>

    <LsCard title="命令探针">
      <LsField label="命令" hint="后端 @KremaCommand 注册的名字" stacked>
        <LsInput v-model="probe" placeholder="versions.list" />
      </LsField>
      <LsField label="参数（JSON）" stacked>
        <LsInput v-model="probeArgs" placeholder='{ "channel": "release" }' />
      </LsField>

      <div class="dev-row">
        <LsButton variant="second" size="sm" :disabled="probePending" @click="runProbe">
          {{ probePending ? '执行中' : '执行' }}
        </LsButton>
        <LsBadge variant="ghost">返回值为原始 JSON</LsBadge>
      </div>

      <pre v-if="probeResult" class="dev-pre">{{ probeResult }}</pre>
    </LsCard>

    <LsCard title="已注册命令">
      <div v-if="commandError" class="dev-row">
        <p class="meta-text">{{ commandError }}</p>
      </div>
      <LsList v-else :items="commands.map((name) => ({ key: name, title: name }))">
        <template #right="{ item }">
          <LsPillButton variant="ghost" @click="probe = String(item.key)">填入</LsPillButton>
        </template>
        <template #empty>
          <span class="meta-text">后端尚未实现 dev.commands，无法枚举。</span>
        </template>
      </LsList>
    </LsCard>

    <LsCard title="路径速查">
      <div class="dev-row">
        <LsButton variant="ghost" size="sm" @click="reveal('data')">数据目录</LsButton>
        <LsButton variant="ghost" size="sm" @click="reveal('logs')">日志目录</LsButton>
        <LsButton variant="ghost" size="sm" @click="reveal('cache')">缓存目录</LsButton>
        <LsButton variant="ghost" size="sm" @click="reveal('game')">游戏目录</LsButton>
      </div>
    </LsCard>
  </div>
</template>

<style scoped>
.dev-row {
  display: flex;
  align-items: center;
  gap: var(--space-compact);
  flex-wrap: wrap;
  margin: var(--space-regular) 0;
}

.dev-pre {
  margin: var(--space-regular) 0 0;
  padding: var(--space-regular);
  max-height: 20rem;
  overflow: auto;
  border: 1px solid var(--border);
  border-radius: var(--radius-small);
  background: var(--bg-deep);
  color: var(--text);
  font-size: var(--text-meta);
  line-height: 1.6;
  white-space: pre-wrap;
  word-break: break-word;
}
</style>
