<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsText, LsUndoRedo } from '@/components'

const value = ref(0)
const undoStack = ref<number[]>([])
const redoStack = ref<number[]>([])

function apply(v: number) {
  undoStack.value.push(value.value)
  value.value = v
  redoStack.value = []
}
function undo() {
  const p = undoStack.value.pop()
  if (p === undefined) return
  redoStack.value.push(value.value)
  value.value = p
}
function redo() {
  const n = redoStack.value.pop()
  if (n === undefined) return
  undoStack.value.push(value.value)
  value.value = n
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">撤销重做</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="apply(value + 1)">+1</LsButton>
      <LsButton size="sm" variant="second" @click="apply(value + 10)">+10</LsButton>
    </div>

    <div class="sec-state">
      <p style="margin: 0 0 12px; font-size: 22px; font-weight: 700; color: var(--heading)">当前值：{{ value }}</p>
      <LsUndoRedo :can-undo="undoStack.length > 0" :can-redo="redoStack.length > 0" @undo="undo" @redo="redo" />
    </div>

    <p class="sec-note">
      目标期望效果：先点 +1/+10 修改值（每次入撤销栈），再用「撤销/重做」按钮逐步回退与前进；
      栈为空时对应按钮禁用。验证撤销重做控制。
    </p>
  </div>
</template>