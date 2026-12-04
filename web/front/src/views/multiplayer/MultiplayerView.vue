<script setup lang="ts">
import { computed, ref } from 'vue'
import PageHeader from '@/components/shell/PageHeader.vue'
import LsCard from '@/components/base/LsCard.vue'
import LsButton from '@/components/base/LsButton.vue'
import LsBadge from '@/components/base/LsBadge.vue'
import LsPillButton from '@/components/base/LsPillButton.vue'
import LsPill from '@/components/base/LsPill.vue'
import LsInput from '@/components/base/LsInput.vue'
import LsField from '@/components/base/LsField.vue'
import LsBondBar from '@/components/feedback/LsBondBar.vue'
import type { MultiplayerRoom, RoomScope } from '@/apis/types'

/**
 * 联机页
 * 两条路径并列：加入别人的房间（局域网发现 / 直连地址），或自己开房间。
 * 房间列表由 apis/multiplayer.ts 的 multiplayer.rooms 事件增量推送。
 */

const scope = ref<RoomScope>('lan')

/* 示例数据：接通后由 multiplayerApi.discover(scope) + onRooms 替换 */
const rooms = ref<MultiplayerRoom[]>([
  { id: 'r1', name: 'Sky 的生存服', host: '192.168.1.24', players: 3, maxPlayers: 8, versionId: '1.21.4', ping: 12, scope: 'lan' },
  { id: 'r2', name: 'Furry 创造', host: '192.168.1.51', players: 1, maxPlayers: 4, versionId: '1.21.4', ping: 34, scope: 'lan' },
])

const filtered = computed(() => rooms.value.filter((room) => room.scope === scope.value))

const joining = ref<string | null>(null)

function join(room: MultiplayerRoom) {
  joining.value = room.id
}

/* 直连 */
const directAddress = ref('')

/* 开房 */
const hostVersion = ref('1.21.4')
const hostMaxPlayers = ref(8)
const hosting = ref(false)

function pingVariant(ping: number) {
  if (ping <= 40) return 'success'
  if (ping <= 90) return 'warning'
  return 'error'
}
</script>

<template>
  <div class="page">
    <PageHeader eyebrow="Multiplayer" title="联机" desc="加入同一网络下的房间，或用直连地址连接指定服务器。">
      <template #actions>
        <LsButton variant="second" size="sm">刷新列表</LsButton>
      </template>
    </PageHeader>

    <div class="page-split">
      <section>
        <LsCard title="可用房间">
          <template #header>
            <div class="mp-head">
              <h2 class="mp-head__title">可用房间</h2>
              <div class="mp-head__switch">
                <LsPillButton
                  :variant="scope === 'lan' ? 'solid' : 'ghost'"
                  :active="scope === 'lan'"
                  @click="scope = 'lan'"
                >局域网</LsPillButton>
                <LsPillButton
                  :variant="scope === 'online' ? 'solid' : 'ghost'"
                  :active="scope === 'online'"
                  @click="scope = 'online'"
                >在线大厅</LsPillButton>
              </div>
            </div>
          </template>

          <div v-if="!filtered.length" class="mp-empty">
            <LsBondBar :height="'24px'">
              <template #markers>未发现房间</template>
            </LsBondBar>
            <p class="meta-text">确认游戏已开放局域网，或改用直连地址。</p>
          </div>

          <ul v-else class="mp-rooms">
            <li v-for="room in filtered" :key="room.id" class="mp-room">
              <div class="mp-room__main">
                <div class="mp-room__title">
                  <span class="mp-room__name">{{ room.name }}</span>
                  <LsPill :variant="pingVariant(room.ping)" size="sm">{{ room.ping }} ms</LsPill>
                </div>
                <span class="meta-text">{{ room.host }} · {{ room.versionId }}</span>
              </div>
              <div class="mp-room__side">
                <span class="mp-room__players">{{ room.players }}/{{ room.maxPlayers }}</span>
                <LsButton
                  variant="primary"
                  size="sm"
                  :disabled="joining === room.id"
                  @click="join(room)"
                >{{ joining === room.id ? '连接中' : '加入' }}</LsButton>
              </div>
            </li>
          </ul>
        </LsCard>
      </section>

      <aside>
        <LsCard title="直连">
          <LsField label="服务器地址" hint="形如 127.0.0.1:25565" stacked>
            <LsInput v-model="directAddress" placeholder="主机:端口" />
          </LsField>
          <LsButton variant="second" block :disabled="!directAddress">连接</LsButton>
        </LsCard>

        <LsCard title="开一个房间" accent="gold">
          <LsField label="使用版本">
            <LsPill size="sm">1.21.4</LsPill>
          </LsField>
          <LsField label="人数上限">
            <LsInput v-model="hostMaxPlayers" type="number" />
          </LsField>
          <LsField label="可见范围">
            <LsBadge variant="side">仅局域网</LsBadge>
          </LsField>
          <LsButton variant="primary" block @click="hosting = !hosting">
            {{ hosting ? '结束房间' : '创建房间' }}
          </LsButton>
          <p class="meta-text">{{ hostVersion }} · 房主需保持游戏运行</p>
        </LsCard>
      </aside>
    </div>
  </div>
</template>

<style scoped>
.mp-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: var(--space-regular);
  flex-wrap: wrap;
}

.mp-head__title {
  margin: 0;
  font-size: var(--text-title);
  font-weight: 600;
  color: var(--heading);
}

.mp-head__switch {
  display: flex;
  gap: var(--space-tight);
}

.mp-empty {
  display: flex;
  flex-direction: column;
  gap: var(--space-compact);
  padding: var(--space-comfortable) 0;
}

.mp-rooms {
  list-style: none;
  margin: 0;
  padding: 0;
  display: flex;
  flex-direction: column;
}

.mp-room {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: var(--space-regular);
  padding: var(--space-regular) 0;
  border-bottom: 1px solid var(--border);
}
.mp-room:last-child { border-bottom: none; }

.mp-room__main {
  display: flex;
  flex-direction: column;
  gap: var(--space-tight);
  min-width: 0;
}

.mp-room__title {
  display: flex;
  align-items: center;
  gap: var(--space-compact);
}

.mp-room__name {
  font-size: var(--text-row);
  font-weight: 600;
  color: var(--heading);
}

.mp-room__side {
  display: flex;
  align-items: center;
  gap: var(--space-regular);
  flex: none;
}

.mp-room__players {
  font-size: var(--text-value);
  font-weight: 600;
  color: var(--muted);
  font-variant-numeric: tabular-nums;
}
</style>
