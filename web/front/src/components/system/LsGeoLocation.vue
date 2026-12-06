<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsGeoLocation · 定位获取
 */
export interface LsCoords { latitude: number; longitude: number; accuracy?: number }

const emit = defineEmits<{ (e: 'success', coords: LsCoords): void; (e: 'error', err: unknown): void }>()
const coords = ref<LsCoords | null>(null)
const error = ref<unknown>(null)
const loading = ref(false)

function locate() {
  if (!('geolocation' in navigator)) { error.value = new Error('geolocation unsupported'); emit('error', error.value); return }
  loading.value = true
  navigator.geolocation.getCurrentPosition(
    (pos) => {
      coords.value = { latitude: pos.coords.latitude, longitude: pos.coords.longitude, accuracy: pos.coords.accuracy }
      loading.value = false
      emit('success', coords.value)
    },
    (err) => { error.value = err; loading.value = false; emit('error', err) },
  )
}
</script>

<template>
  <div class="ls-geo" style="display: contents"><slot :coords="coords" :error="error" :loading="loading" :locate="locate" /></div>
</template>