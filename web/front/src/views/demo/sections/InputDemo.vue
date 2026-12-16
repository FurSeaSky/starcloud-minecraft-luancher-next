<script setup lang="ts">
import { ref } from 'vue'
import { LsInput, LsText } from '@/components'

const normal = ref('')
const errorVal = ref('not-a-device')
const okVal = ref('light-stone')
const pwd = ref('')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">基础与状态</LsText>
    <LsInput v-model="normal" label="设备代号" placeholder="输入设备代号…" class="sec-field" />
    <LsInput
      v-model="errorVal"
      label="校验失败"
      status="error"
      message="设备代号格式不正确"
      class="sec-field"
    />
    <LsInput
      v-model="okVal"
      label="校验通过"
      status="success"
      message="代号可用"
      class="sec-field"
    />

    <LsText variant="h3">其他</LsText>
    <LsInput v-model="pwd" type="password" label="密码" placeholder="••••••••" class="sec-field" />
    <LsInput model-value="被禁用的输入" label="禁用态" disabled class="sec-field" />
  </div>
</template>
