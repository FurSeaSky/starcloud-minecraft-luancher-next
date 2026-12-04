<script setup lang="ts">
import { ref } from 'vue'
import PageHeader from '@/components/shell/PageHeader.vue'
import LsCard from '@/components/base/LsCard.vue'
import LsButton from '@/components/base/LsButton.vue'
import LsBadge from '@/components/base/LsBadge.vue'
import LsSwitch from '@/components/base/LsSwitch.vue'
import LsSlider from '@/components/base/LsSlider.vue'
import LsInput from '@/components/base/LsInput.vue'
import LsField from '@/components/base/LsField.vue'
import LsSelect from '@/components/data/LsSelect.vue'
import LsPillButton from '@/components/base/LsPillButton.vue'
import LsPill from '@/components/base/LsPill.vue'
import { isLight, changeLight } from '@/assets/theme'

/**
 * 设置页
 * 四个分节共用一套行布局（LsField），改一项写一项，不做「保存」按钮式的整页提交。
 * 读写入口：apis/settings.ts。
 */

const language = ref<'zh-CN' | 'en-US'>('zh-CN')
const mirror = ref<'official' | 'bmclapi'>('official')
const concurrent = ref(4)
const memoryMb = ref(4096)
const jvmArgs = ref('')
const closeToTray = ref(true)
const gameDir = ref('~/starcloud/game')

const account = ref<{ name: string; kind: string } | null>(null)

const languageOptions = [
  { value: 'zh-CN', label: '简体中文' },
  { value: 'en-US', label: 'English' },
]

const mirrorOptions = [
  { value: 'official', label: '官方源' },
  { value: 'bmclapi', label: 'BMCLAPI 镜像' },
]

const sections = [
  { key: 'account', label: '账号' },
  { key: 'game', label: '游戏' },
  { key: 'download', label: '下载' },
  { key: 'appearance', label: '外观' },
]

/**
 * 用 scrollIntoView 而不是路由 hash：hash 历史下 #x 会叠在 #/settings 之后，
 * 浏览器只在首帧滚一次，之后切换分节不再生效。
 */
function jumpTo(key: string) {
  document.getElementById(key)?.scrollIntoView({ block: 'start', behavior: 'smooth' })
}

/** 未接后端前，本地切换即时生效，便于目视验收 */
function toggleLight(value: boolean) {
  changeLight(value)
}
</script>

<template>
  <div class="page">
    <PageHeader eyebrow="Settings" title="设置" desc="修改后立即生效；标注需重启的项除外。">
      <template #actions>
        <LsButton variant="ghost" size="sm">恢复默认</LsButton>
      </template>
    </PageHeader>

    <nav class="settings-nav" aria-label="设置分节">
      <LsPillButton
        v-for="item in sections"
        :key="item.key"
        variant="ghost"
        @click="jumpTo(item.key)"
      >{{ item.label }}</LsPillButton>
    </nav>

    <LsCard id="account" title="账号">
      <div class="settings-account">
        <div class="settings-account__main">
          <span class="settings-account__name">{{ account ? account.name : '尚未添加账号' }}</span>
          <span class="meta-text">
            {{ account ? account.kind : '登录后才可启动游戏；离线账号仅本地有效。' }}
          </span>
        </div>
        <div class="settings-account__actions">
          <LsButton variant="second" size="sm">微软登录</LsButton>
          <LsButton variant="ghost" size="sm">离线账号</LsButton>
        </div>
      </div>
    </LsCard>

    <LsCard id="game" title="游戏">
      <LsField label="游戏目录" hint="版本、存档与模组都安装在此处" stacked>
        <div class="settings-inline">
          <LsInput v-model="gameDir" />
          <LsButton variant="second" size="sm">选择</LsButton>
          <LsButton variant="ghost" size="sm">打开</LsButton>
        </div>
      </LsField>

      <LsField label="默认内存上限" hint="按物理内存的四分之一起步通常足够">
        <LsSlider v-model="memoryMb" :min="1024" :max="32768" :step="512" unit=" MB" />
      </LsField>

      <LsField label="附加 JVM 参数" hint="留空使用客户端默认参数" stacked>
        <LsInput v-model="jvmArgs" placeholder="-XX:+UseG1GC -XX:MaxGCPauseMillis=50" />
      </LsField>
    </LsCard>

    <LsCard id="download" title="下载">
      <LsField label="下载源" hint="镜像源在国内网络下更快，内容与官方一致">
        <LsSelect v-model="mirror" :options="mirrorOptions" />
      </LsField>

      <LsField label="同时下载数" hint="过高会争抢带宽，反而拉长总时长">
        <LsSlider v-model="concurrent" :min="1" :max="16" :step="1" unit=" 个" />
      </LsField>
    </LsCard>

    <LsCard id="appearance" title="外观与行为">
      <LsField label="界面语言">
        <LsSelect v-model="language" :options="languageOptions" />
      </LsField>

      <LsField label="深色主题" hint="跟随系统或手动切换，仅影响界面">
        <LsSwitch :model-value="!isLight" @change="toggleLight(!$event)" />
      </LsField>

      <LsField label="关闭时最小化到托盘" hint="保留下载与游戏进程">
        <LsSwitch v-model="closeToTray" />
      </LsField>

      <LsField label="当前状态">
        <LsPill variant="ghost" size="sm">v0.1.0</LsPill>
        <LsBadge variant="info">预发布</LsBadge>
      </LsField>
    </LsCard>
  </div>
</template>

<style scoped>
.settings-nav {
  display: flex;
  gap: var(--space-tight);
  flex-wrap: wrap;
  margin-bottom: var(--space-regular);
}

.settings-account {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: var(--space-comfortable);
  flex-wrap: wrap;
}

.settings-account__main {
  display: flex;
  flex-direction: column;
  gap: var(--space-tight);
  min-width: 0;
}

.settings-account__name {
  font-size: var(--text-name);
  font-weight: 600;
  color: var(--heading);
}

.settings-account__actions {
  display: flex;
  gap: var(--space-compact);
}

.settings-inline {
  display: flex;
  align-items: center;
  gap: var(--space-compact);
  width: 100%;
}
.settings-inline :deep(.ls-field) { flex: 1; margin: 0; }
</style>
