<script setup lang="ts">
import { onMounted, ref } from 'vue'
import {
  getAppVersion,
  isShellAvailable,
  listVersions,
  type VersionChannel,
  type VersionSummary,
} from './api/krema'

const shellAvailable = isShellAvailable()
const appVersion = ref('')
const versions = ref<VersionSummary[]>([])
const channel = ref<VersionChannel | ''>('')
const loading = ref(false)
const error = ref('')

async function loadVersion() {
  if (!shellAvailable) return
  try {
    appVersion.value = await getAppVersion()
  } catch (e) {
    error.value = `app.version failed: ${describe(e)}`
  }
}

async function loadVersions() {
  if (!shellAvailable) return
  loading.value = true
  error.value = ''
  try {
    versions.value = await listVersions(channel.value || undefined)
  } catch (e) {
    versions.value = []
    error.value = `versions.list failed: ${describe(e)}`
  } finally {
    loading.value = false
  }
}

function describe(e: unknown): string {
  return e instanceof Error ? e.message : String(e)
}

onMounted(() => {
  loadVersion()
  loadVersions()
})
</script>

<template>
  <main class="shell">
    <header>
      <h1>Starcloud</h1>
      <p class="subtitle">Krema shell · 技术验证页</p>
    </header>

    <p v-if="!shellAvailable" class="notice">
      当前页面没有 Krema 桥接，说明它运行在普通浏览器里。请通过 <code>krema dev</code> 打开。
    </p>

    <section class="card">
      <h2>后端版本</h2>
      <p><code>app.version</code> → {{ appVersion || '（尚未返回）' }}</p>
    </section>

    <section class="card">
      <h2>版本列表</h2>
      <div class="controls">
        <label>
          渠道
          <select v-model="channel">
            <option value="">全部</option>
            <option value="release">正式版</option>
            <option value="snapshot">快照</option>
          </select>
        </label>
        <button :disabled="!shellAvailable || loading" @click="loadVersions">
          {{ loading ? '拉取中…' : '拉取版本列表' }}
        </button>
        <span v-if="versions.length" class="count">{{ versions.length }} 条</span>
      </div>

      <p v-if="error" class="error">{{ error }}</p>

      <table v-if="versions.length">
        <thead>
          <tr>
            <th>id</th>
            <th>type</th>
            <th>releaseTime</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="v in versions.slice(0, 50)" :key="v.id">
            <td>{{ v.id }}</td>
            <td>{{ v.type }}</td>
            <td>{{ v.releaseTime }}</td>
          </tr>
        </tbody>
      </table>
      <p v-if="versions.length > 50" class="hint">仅显示前 50 条。</p>
    </section>
  </main>
</template>
