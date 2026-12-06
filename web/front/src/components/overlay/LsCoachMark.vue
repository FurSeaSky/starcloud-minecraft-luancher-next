<script setup lang="ts">
/**
 * LsCoachMark · 引导高亮
 * 新功能引导。
 */
withDefaults(defineProps<{
  visible?: boolean
  title?: string
  desc?: string
  step?: number
  total?: number
}>(), { visible: false, title: '', desc: '', step: 1, total: 1 })

const emit = defineEmits<{ (e: 'close'): void; (e: 'next'): void; (e: 'prev'): void }>()
</script>

<template>
  <div v-if="visible" class="ls-cmk">
    <div class="ls-cmk__card">
      <h4 class="ls-cmk__title">{{ title }}</h4>
      <p class="ls-cmk__desc">{{ desc }}</p>
      <div class="ls-cmk__foot">
        <span class="ls-cmk__count">{{ step }} / {{ total }}</span>
        <div class="ls-cmk__actions">
          <button class="ls-cmk__btn" type="button" @click="emit('prev')">上一步</button>
          <button class="ls-cmk__btn ls-cmk__btn--primary" type="button" @click="emit('next')">下一步</button>
        </div>
      </div>
      <button class="ls-cmk__close" type="button" aria-label="跳过" @click="emit('close')">×</button>
    </div>
  </div>
</template>

<style scoped>
.ls-cmk { position: relative; padding: 2px; border: 2px solid var(--side, var(--core)); border-radius: 6px; }
.ls-cmk__card { position: relative; padding: 16px; background: var(--card); border-radius: 4px; }
.ls-cmk__title { margin: 0 0 6px; font-size: 15px; color: var(--heading); }
.ls-cmk__desc { margin: 0 0 14px; font-size: 13px; color: var(--text); }
.ls-cmk__foot { display: flex; align-items: center; justify-content: space-between; }
.ls-cmk__count { font-size: 12px; color: var(--muted); }
.ls-cmk__actions { display: flex; gap: 8px; }
.ls-cmk__btn { padding: 6px 14px; font-family: inherit; font-size: 12.5px; font-weight: 600; border-radius: 3px; cursor: pointer; background: transparent; color: var(--muted); border: 1px solid var(--border); }
.ls-cmk__btn--primary { background: var(--side, var(--core)); color: var(--on-side); border: none; }
.ls-cmk__close { position: absolute; top: 6px; right: 8px; border: none; background: transparent; color: var(--muted); cursor: pointer; font-size: 16px; padding: 0; }
</style>