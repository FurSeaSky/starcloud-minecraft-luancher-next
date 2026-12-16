<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsFeatureFlag, LsText } from '@/components'

const flags = ref<Record<string, boolean>>({ newUI: true })
</script>

<template>
  <div class="sec">
    <LsText variant="h3">特性开关</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="flags.newUI = !flags.newUI">newUI：{{ flags.newUI ? '开' : '关' }}</LsButton>
    </div>

    <div class="sec-state">
      <LsFeatureFlag flag="newUI" :flags="flags">
        <div class="box">新界面特性已开启</div>
        <template #off><div class="box box--off">旧界面（特性关闭）</div></template>
      </LsFeatureFlag>
    </div>

    <p class="sec-note">
      目标期望效果：通过 flag 从 flags 映射取值决定渲染 on/off 插槽，切换开关实时切换两套内容；
      验证特性开关渲染。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 16px; text-align: center; color: #fff; background: var(--side, var(--core)); border-radius: 6px; font-size: 13px; }
.box--off { color: var(--text); background: var(--bg-deep); }
</style>