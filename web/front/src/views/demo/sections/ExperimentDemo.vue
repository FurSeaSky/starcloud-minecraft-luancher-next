<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsExperiment, LsText } from '@/components'

const variant = ref('control')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">A/B 实验</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="variant = 'control'">对照 control</LsButton>
      <LsButton size="sm" variant="second" @click="variant = 'variantA'">实验 A</LsButton>
      <LsButton size="sm" variant="second" @click="variant = 'variantB'">实验 B</LsButton>
    </div>

    <div class="sec-state">
      <LsExperiment :variant="variant" :variants="['control', 'variantA', 'variantB']">
        <template #default="{ variant: v }">
          <div class="box" :class="v">当前分桶：{{ v }}</div>
        </template>
      </LsExperiment>
    </div>

    <p class="sec-note">
      目标期望效果：通过 variant prop 切换实验分桶（默认为 variants[0]），插槽以作用域形式拿到当前 bucket；
      用于 A/B 实验分流渲染。验证实验包装。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 16px; text-align: center; color: #fff; background: #6b7280; border-radius: 6px; font-size: 13px; }
.box.variantA { background: #f59e0b; }
.box.variantB { background: #10b981; }
</style>