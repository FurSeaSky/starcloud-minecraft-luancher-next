<script setup lang="ts">
import { defineComponent, h, ref } from 'vue'
import { LsButton, LsErrorBoundary, LsText } from '@/components'

const crash = ref(false)

/* 受控子组件：crash 为真时在渲染期抛出异常 */
const Bomb = defineComponent({
  props: { crash: Boolean },
  setup(props) {
    return () => {
      if (props.crash) throw new Error('模拟子组件渲染异常：无法读取 undefined 的属性')
      return h('div', { class: 'sec-ok' }, '子组件渲染正常 ✓')
    }
  },
})

function recover(reset: () => void) {
  crash.value = false
  reset()
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">错误边界</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="crash = true">触发异常</LsButton>
    </div>

    <div class="sec-state">
      <LsErrorBoundary>
        <template #fallback="{ error, reset }">
          <div class="sec-col" style="margin: 0">
            <strong style="color: #dc2626">已捕获错误</strong>
            <span>{{ error.message }}</span>
            <LsButton size="sm" @click="recover(reset)">重试</LsButton>
          </div>
        </template>
        <Bomb :crash="crash" />
      </LsErrorBoundary>
    </div>

    <p class="sec-note">
      目标期望效果：点击「触发异常」后，子组件渲染期抛错被边界捕获，替换为 fallback 插槽（含错误信息）；
      点击「重试」先解除异常标记再复位边界，子组件恢复为「渲染正常 ✓」。验证错误兜底与恢复闭环。
    </p>
  </div>
</template>

<style scoped>
.sec-ok { padding: 8px 0; color: #16a34a; }
</style>