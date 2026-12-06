<script setup lang="ts">
import { LsGeoLocation, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">定位</LsText>
    <div class="sec-state">
      <LsGeoLocation>
        <template #default="{ coords, error, loading, locate }">
          <button class="btn" type="button" :disabled="loading" @click="locate">{{ loading ? '定位中…' : '获取当前位置' }}</button>
          <div v-if="coords" class="out">
            纬度 {{ coords.latitude.toFixed(5) }} · 经度 {{ coords.longitude.toFixed(5) }}
            <span v-if="coords.accuracy"> · 精度 ±{{ Math.round(coords.accuracy) }}m</span>
          </div>
          <div v-if="error" class="err">定位失败：{{ String(error) }}</div>
        </template>
      </LsGeoLocation>
    </div>

    <p class="sec-note">
      目标期望效果：点击按钮调用 navigator.geolocation 获取定位，成功后显示经纬度与精度；拒绝授权或浏览器不支持则走 error；
      浏览器会弹出授权请求。验证定位获取。
    </p>
  </div>
</template>

<style scoped>
.btn { padding: 8px 14px; font-family: inherit; font-size: 13px; color: var(--text); background: var(--card); border: 1px solid var(--border); border-radius: 4px; cursor: pointer; }
.btn:disabled { opacity: .5; cursor: not-allowed; }
.out { margin-top: 10px; font-size: 13px; color: var(--text); }
.err { margin-top: 10px; font-size: 13px; color: #dc2626; }
</style>