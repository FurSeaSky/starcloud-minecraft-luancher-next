<script setup lang="ts">
/**
 * LsBondBar · 关系色带
 * 以「倾诉 → · → 包容」渐变展示双侧关系的连续谱；
 * 表面带「呼吸」动效（亮色灵动，暗色沉重）。
 * 注：渐变本身即双侧光谱，不属于单一侧别，故沿用光谱色。
 */
withDefaults(defineProps<{
  height?: string
  /** 是否显示「倾诉 → · → 包容」刻度；可用 #markers 覆盖 */
  markers?: boolean
}>(), { height: '38px', markers: true })
</script>

<template>
  <div class="ls-bond-wrap">
    <div class="ls-bond motion-breath" :style="{ height }">
      <slot name="markers">
        <span v-if="markers" class="ls-bond__markers">倾诉 → · → 包容</span>
      </slot>
    </div>
    <slot name="caption" />
  </div>
</template>

<style scoped>
.ls-bond-wrap { margin: 18px 0 8px; }

.ls-bond {
  position: relative;
  border-radius: 3px;
  overflow: hidden;
  /* 光谱色（亮色） */
  --breath-color-a: #4A5A6A;
  --breath-color-b: #6E6878;
  --breath-color-c: #8A6E72;
}
/* 光谱色（暗色） */
:global(html.dark) .ls-bond {
  --breath-color-a: #8FA2B4;
  --breath-color-b: #8A8494;
  --breath-color-c: #C4A6AA;
}

.ls-bond__markers {
  position: absolute;
  inset: 0;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 10px;
  letter-spacing: .2em;
  color: rgba(240, 236, 230, .9);
  font-weight: 600;
  pointer-events: none;
  z-index: 1;
}
:global(html.dark) .ls-bond__markers { color: rgba(35, 39, 48, .85); }
</style>
