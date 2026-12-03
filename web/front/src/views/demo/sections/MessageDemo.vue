<script setup lang="ts">
import { LsButton, LsMessage, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">四态浮层消息</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="LsMessage.success('分区校验通过')">成功</LsButton>
      <LsButton variant="second" @click="LsMessage.warning('设备电量低于 20%')">警告</LsButton>
      <LsButton variant="primary" @click="LsMessage.error('刷入失败：哈希不匹配')">错误</LsButton>
      <LsButton variant="ghost" @click="LsMessage.info('正在连接设备…')">信息</LsButton>
    </div>

    <LsText variant="h3">标题 + 正文</LsText>
    <div class="sec-row">
      <LsButton
        variant="second"
        @click="LsMessage.success({ title: '备份完成', content: '基带与 EFS 已保存到本地，耗时 42s' })"
      >带标题的成功消息</LsButton>
    </div>
    <p class="sec-note">点击浮层可立即关闭；默认 3s 自动消失，命令式调用 LsMessage.info(content | options)。</p>
  </div>
</template>
