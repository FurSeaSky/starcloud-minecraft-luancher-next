<script setup lang="ts">
import { ref, onErrorCaptured } from 'vue'

/**
 * LsErrorBoundary · 错误边界
 * 子组件异常兜底。
 */
const error = ref<Error | null>(null)
function reset() { error.value = null }
onErrorCaptured((err) => { error.value = err; return false })
</script>

<template>
  <div v-if="error" class="ls-eb">
    <slot name="fallback" :error="error" :reset="reset">
      <div class="ls-eb__box">
        <h4 class="ls-eb__title">发生错误</h4>
        <p class="ls-eb__msg">{{ error.message }}</p>
        <button class="ls-eb__btn" type="button" @click="reset">重试</button>
      </div>
    </slot>
  </div>
  <slot v-else />
</template>

<style scoped>
.ls-eb__box { display: flex; flex-direction: column; align-items: center; gap: 8px; padding: 32px 20px; text-align: center; }
.ls-eb__title { margin: 0; font-size: 15px; color: #dc2626; }
.ls-eb__msg { margin: 0; font-size: 13px; color: var(--muted); }
.ls-eb__btn { padding: 8px 18px; font-family: inherit; font-size: 13px; font-weight: 600; border-radius: 3px; cursor: pointer; background: var(--side, var(--core)); color: var(--on-side); border: none; }
</style>