<script setup lang="ts">
import { LsFocusTrap, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">焦点锁定</LsText>
    <div class="sec-state">
      <LsFocusTrap>
        <div class="modal">
          <p style="margin: 0 0 12px; font-weight: 600">点击下方按钮后，用 Tab 键循环焦点</p>
          <div style="display: flex; gap: 10px;">
            <button class="btn" type="button">按钮 1</button>
            <button class="btn" type="button">按钮 2</button>
            <input class="btn" placeholder="输入框" />
            <button class="btn" type="button">按钮 3</button>
          </div>
        </div>
      </LsFocusTrap>
    </div>

    <p class="sec-note">
      目标期望效果：容器内的可聚焦元素被锁定，Tab 键在首尾之间循环（最后一个 Tab 回第一个，Shift+Tab 反向）；
      验证键盘焦点陷阱。
    </p>
  </div>
</template>

<style scoped>
.modal { padding: 18px; background: var(--card); border: 1px solid var(--border); border-radius: 6px; font-size: 13px; color: var(--text); }
.btn { padding: 8px 14px; font-family: inherit; font-size: 13px; color: var(--text); background: var(--bg-deep); border: 1px solid var(--border); border-radius: 4px; }
</style>