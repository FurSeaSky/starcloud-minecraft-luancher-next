<script setup lang="ts">
import { computed, onBeforeUnmount, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import AppMark from '@/components/shell/AppMark.vue'
import ShellIcon from '@/components/shell/ShellIcon.vue'
import type { ShellIconName } from '@/components/shell/ShellIcon.vue'
import LsDialog from '@/components/feedback/LsDialog.vue'
import LsInput from '@/components/base/LsInput.vue'
import LsButton from '@/components/base/LsButton.vue'
import { LsMessage } from '@/components/feedback/message'
import { useDevMode } from '@/composables/useDevMode'
import { appApi } from '@/apis'
import { apiErrorText } from '@/apis/invoke'

/**
 * 外壳：TopBar / NavigationRail / Content / StatusBar 四分区。
 * 四区尺寸全部来自 shell.css 的 --shell-* 变量，这里不出现裸数值。
 */
interface Destination {
  key: string
  label: string
  icon: ShellIconName
  name: string
}

const destinations: Destination[] = [
  { key: 'launch', label: '启动', icon: 'launch', name: 'launch' },
  { key: 'download', label: '下载', icon: 'download', name: 'download' },
  { key: 'multiplayer', label: '联机', icon: 'multiplayer', name: 'multiplayer' },
  { key: 'settings', label: '设置', icon: 'settings', name: 'settings' },
  { key: 'about', label: '关于', icon: 'about', name: 'about' },
]

const route = useRoute()
const router = useRouter()
const { unlocked, unlock } = useDevMode()

/** 开发者入口只在解锁后才作为一级目的地出现，避免隐藏项被键盘漫游撞到 */
const navItems = computed<Destination[]>(() =>
  unlocked.value
    ? [...destinations, { key: 'developer', label: '开发者', icon: 'developer', name: 'developer' }]
    : destinations,
)

const activeName = computed(() => String(route.name ?? 'launch'))

function go(item: Destination) {
  router.push({ name: item.name })
}

/* ---- 退出 ---- */
const quitting = ref(false)

async function quit() {
  if (quitting.value) return
  quitting.value = true
  try {
    await appApi.quit()
  } catch (error) {
    LsMessage.error({ title: '退出失败', content: apiErrorText(error) })
  } finally {
    quitting.value = false
  }
}

/* ---- logo 三连击 → 密码 ---- */
const TRIPLE_CLICK_WINDOW = 900
const clicks = ref<number[]>([])
const passwordOpen = ref(false)
const password = ref('')
const passwordError = ref('')

function onLogoTap() {
  if (unlocked.value) {
    router.push({ name: 'developer' })
    return
  }
  const now = Date.now()
  clicks.value = [...clicks.value, now].filter((t) => now - t <= TRIPLE_CLICK_WINDOW).slice(-3)
  if (clicks.value.length < 3) return
  clicks.value = []
  password.value = ''
  passwordError.value = ''
  passwordOpen.value = true
}

function confirmPassword() {
  if (unlock(password.value)) {
    passwordOpen.value = false
    router.push({ name: 'developer' })
    return
  }
  passwordError.value = '口令不正确'
}

watch(passwordOpen, (open) => {
  if (!open) password.value = ''
})

onBeforeUnmount(() => {
  clicks.value = []
})

/* ---- 账号 ---- */
const accountName = ref('未登录')
</script>

<template>
  <div class="shell">
    <header class="shell__topbar">
      <button class="shell__identity" type="button" aria-label="Starcloud" @click="onLogoTap">
        <AppMark class="shell__mark" size="1.5rem" />
        <span class="shell__title">Starcloud</span>
      </button>

      <div class="shell__account">
        <span class="shell__account-name">{{ accountName }}</span>
        <button class="shell__icon-btn" type="button" title="退出" @click="quit">
          <ShellIcon name="quit" />
        </button>
      </div>
    </header>

    <nav class="shell__rail" aria-label="主导航">
      <button
        v-for="item in navItems"
        :key="item.key"
        class="shell__rail-item"
        :class="{ 'shell__rail-item--active': activeName === item.key }"
        type="button"
        :aria-current="activeName === item.key ? 'page' : undefined"
        @click="go(item)"
      >
        <ShellIcon :name="item.icon" />
        <span>{{ item.label }}</span>
      </button>
    </nav>

    <main class="shell__content">
      <RouterView v-slot="{ Component }">
        <!-- out-in：避免两个页面的进场动画叠在同一帧 -->
        <Transition name="page" mode="out-in">
          <component :is="Component" />
        </Transition>
      </RouterView>
    </main>

    <footer class="shell__status">
      <span>就绪</span>
      <span class="shell__status-sep" />
      <span>无活动任务</span>
    </footer>

    <LsDialog v-model:open="passwordOpen" title="开发者选项" width="22rem">
      <LsInput
        v-model="password"
        label="口令"
        type="password"
        placeholder="输入访问口令"
        :status="passwordError ? 'error' : 'default'"
        :message="passwordError"
        @enter="confirmPassword"
      />
      <template #footer>
        <LsButton variant="ghost" @click="passwordOpen = false">取消</LsButton>
        <LsButton variant="primary" @click="confirmPassword">解锁</LsButton>
      </template>
    </LsDialog>
  </div>
</template>

<style scoped>
.shell {
  display: grid;
  grid-template-columns: var(--shell-rail-w) minmax(0, 1fr);
  grid-template-rows: var(--shell-topbar-h) minmax(0, 1fr) var(--shell-status-h);
  grid-template-areas:
    'topbar topbar'
    'rail   content'
    'rail   status';
  height: 100vh;
  background: var(--bg);
  color: var(--text);
  transition: background .35s ease, color .35s ease;
}

/* ---- TopBar：只放身份与全局动作 ---- */
.shell__topbar {
  grid-area: topbar;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: var(--space-comfortable);
  padding: 0 var(--space-spacious);
  background: var(--card);
  border-bottom: 1px solid var(--border);
}

.shell__identity {
  display: flex;
  align-items: center;
  gap: var(--space-compact);
  padding: var(--space-tight) var(--space-tight);
  border: none;
  border-radius: var(--radius-small);
  background: transparent;
  color: var(--heading);
  font-family: inherit;
  cursor: default;
  /* 连击是隐藏手势，刻意不给悬停反馈 */
  -webkit-user-select: none;
  user-select: none;
}

.shell__mark { color: var(--heading); }

.shell__title {
  font-size: var(--text-name);
  font-weight: 700;
  letter-spacing: .02em;
}

.shell__account {
  display: flex;
  align-items: center;
  gap: var(--space-compact);
}

.shell__account-name {
  font-size: var(--text-value);
  font-weight: 600;
  color: var(--muted);
}

.shell__icon-btn {
  display: grid;
  place-items: center;
  width: 2rem;
  height: 2rem;
  padding: 0;
  border: 1px solid transparent;
  border-radius: var(--radius-small);
  background: transparent;
  color: var(--muted);
  cursor: pointer;
  transition:
    color var(--motion-switch-fade, .15s) ease,
    background var(--motion-switch-fade, .15s) ease,
    border-color var(--motion-switch-fade, .15s) ease;
}
.shell__icon-btn:hover {
  color: var(--heading);
  background: var(--bg-deep);
  border-color: var(--border);
}

/* ---- NavigationRail：只放一级目的地 ---- */
.shell__rail {
  grid-area: rail;
  display: flex;
  flex-direction: column;
  gap: var(--space-tight);
  padding: var(--space-regular) var(--space-compact);
  background: var(--bg-deep);
  border-right: 1px solid var(--border);
  overflow-y: auto;
}

.shell__rail-item {
  display: flex;
  align-items: center;
  gap: var(--space-compact);
  padding: var(--space-compact) var(--space-regular);
  border: none;
  border-radius: var(--radius-small);
  background: transparent;
  color: var(--muted);
  font-family: inherit;
  font-size: var(--text-body);
  font-weight: 600;
  text-align: left;
  cursor: pointer;
  transition:
    background var(--motion-switch-fade, .15s) ease,
    color var(--motion-switch-fade, .15s) ease;
}
.shell__rail-item:hover { color: var(--heading); background: var(--card); }
.shell__rail-item--active {
  background: var(--side, var(--core));
  color: var(--on-side);
}
.shell__rail-item--active:hover {
  background: var(--side, var(--core));
  color: var(--on-side);
}

/* ---- Content：滚动容器，页面自己管边距 ---- */
.shell__content {
  grid-area: content;
  min-height: 0;
  overflow-y: auto;
}

/* ---- StatusBar：只读全局状态，不放按钮 ---- */
.shell__status {
  grid-area: status;
  display: flex;
  align-items: center;
  gap: var(--space-compact);
  padding: 0 var(--space-spacious);
  border-top: 1px solid var(--border);
  background: var(--card);
  color: var(--muted);
  font-size: var(--text-caption);
  letter-spacing: .02em;
}

.shell__status-sep {
  width: var(--space-hairline);
  height: .75rem;
  background: var(--border);
}

/* ---- 页面切换：只用透明度位移，频次高，动效必须轻 ---- */
.page-enter-active,
.page-leave-active {
  transition: opacity .16s var(--motion-ease, ease), transform .16s var(--motion-ease, ease);
}
.page-enter-from,
.page-leave-to {
  opacity: 0;
  transform: translateY(4px);
}
</style>
