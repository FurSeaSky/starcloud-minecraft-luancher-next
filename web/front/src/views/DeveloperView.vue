<script setup lang="ts">
import { useRouter } from 'vue-router'
import { LsButton } from '@/components'

const router = useRouter()

function openDemoIndex() {
  router.push({ name: 'developer-demo' })
}
</script>

<template>
  <div class="developer-view">
    <div class="developer-view__toolbar">
      <LsButton variant="second" size="sm" @click="openDemoIndex">组件总览 Demo</LsButton>
    </div>
    <router-view />
  </div>
</template>

<style scoped>
.developer-view {
  min-height: 100%;
}

.developer-view__toolbar {
  padding: var(--space-comfortable) var(--space-page) 0;
}
</style>