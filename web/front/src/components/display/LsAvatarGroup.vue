<script setup lang="ts">
import LsAvatar from './LsAvatar.vue'

/**
 * LsAvatarGroup · 多头像叠放
 * 协作成员、参与者概览。
 */
export interface LsAvatarItem {
  src?: string
  name?: string
}

withDefaults(defineProps<{
  items?: LsAvatarItem[]
  size?: number
  max?: number
}>(), { items: () => [], size: 28, max: 5 })
</script>

<template>
  <div class="ls-ag">
    <template v-for="(it, i) in items.slice(0, max)" :key="i">
      <LsAvatar class="ls-ag__item" :src="it.src" :name="it.name" :size="size" />
    </template>
    <span v-if="items.length > max" class="ls-ag__more" :style="{ width: `${size}px`, height: `${size}px` }">
      +{{ items.length - max }}
    </span>
  </div>
</template>

<style scoped>
.ls-ag { display: flex; align-items: center; }
.ls-ag__item { border: 2px solid var(--card); margin-left: -8px; }
.ls-ag__item:first-child { margin-left: 0; }
.ls-ag__more {
  margin-left: -8px; display: inline-flex; align-items: center; justify-content: center;
  border-radius: 50%; border: 2px solid var(--card); background: var(--bg-deep);
  color: var(--muted); font-size: 11px; font-weight: 700;
}
</style>