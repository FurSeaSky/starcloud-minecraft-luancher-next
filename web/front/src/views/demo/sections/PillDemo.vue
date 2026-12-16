<script setup lang="ts">
import { LsPill, LsState, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">变体</LsText>
    <div class="sec-row">
      <LsPill variant="side">侧别胶囊</LsPill>
      <LsPill variant="gold">金色胶囊</LsPill>
      <LsPill variant="ghost">幽灵胶囊</LsPill>
      <LsPill variant="success">成功</LsPill>
      <LsPill variant="warning">警告</LsPill>
      <LsPill variant="error">错误</LsPill>
      <LsPill variant="info">信息</LsPill>
    </div>

    <LsText variant="h3">尺寸</LsText>
    <div class="sec-row">
      <LsPill size="sm">sm 小</LsPill>
      <LsPill size="md">md 中</LsPill>
      <LsPill size="lg">lg 大</LsPill>
    </div>

    <LsText variant="h3">内部承载 HTML</LsText>
    <div class="sec-row">
      <LsPill variant="ghost">
        <b>设备</b>&nbsp;·&nbsp;<code>MI-01</code>
      </LsPill>
      <LsPill variant="side">
        <span style="opacity:.75">在线</span><strong style="margin-left:6px">128 台</strong>
      </LsPill>
      <LsPill variant="gold">⚡ <i>快刷模式</i></LsPill>
      <LsPill variant="success" size="lg">✓ <u>校验通过</u></LsPill>
    </div>
    <p class="sec-note">默认插槽渲染任意 HTML；胶囊只是容器，不带交互（交互用胶囊按钮，导航用胶囊导航）。</p>

    <LsText variant="h3">双侧对照</LsText>
    <div class="sec-duo">
      <LsState side="speak" class="sec-state">
        <LsText variant="label">倾诉 · speak</LsText>
        <div class="sec-row">
          <LsPill variant="side">side</LsPill>
          <LsPill variant="ghost">ghost</LsPill>
        </div>
      </LsState>
      <LsState side="hold" class="sec-state">
        <LsText variant="label">包容 · hold</LsText>
        <div class="sec-row">
          <LsPill variant="side">side</LsPill>
          <LsPill variant="ghost">ghost</LsPill>
        </div>
      </LsState>
    </div>
  </div>
</template>

<style scoped>
code {
  font-family: ui-monospace, Consolas, monospace;
  font-size: .92em;
}
</style>
