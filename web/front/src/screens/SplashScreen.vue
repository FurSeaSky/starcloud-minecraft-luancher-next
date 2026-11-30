<script setup lang="ts">
import { onMounted, onBeforeUnmount, ref } from 'vue'

const emit = defineEmits<{
  (e: 'app-splash-finish'): void
}>()

const splashEl = ref<HTMLElement | null>(null)
let hideTimer: ReturnType<typeof setTimeout> | null = null
let finishTimer: ReturnType<typeof setTimeout> | null = null

// 动画总时长：滑入 0.8s + 变色 0.4s + 星星 0.6s + 塑封高光，总计约 3.8s
const ANIMATION_TOTAL = 3800
const FADE_DURATION = 800

onMounted(() => {
  hideTimer = setTimeout(() => {
    splashEl.value?.classList.add('hide')
    finishTimer = setTimeout(() => {
      return emit('app-splash-finish');
    }, FADE_DURATION)
  }, ANIMATION_TOTAL)
})

onBeforeUnmount(() => {
  if (hideTimer) clearTimeout(hideTimer)
  if (finishTimer) clearTimeout(finishTimer)
})
</script>

<template>
  <div ref="splashEl" class="splash">
    <svg
        class="logo-svg"
        viewBox="0 0 400 400"
        fill="none"
        xmlns="http://www.w3.org/2000/svg"
    >
      <!-- 背景色变量，确保星星颜色和背景融为一体 -->
      <defs>
        <mask id="logoMask">
          <rect width="400" height="400" fill="black" />
          <!-- 三个空心方块 -->
          <rect x="60" y="60" width="130" height="130" rx="28" fill="none" stroke="white" stroke-width="8" />
          <rect x="60" y="210" width="130" height="130" rx="28" fill="none" stroke="white" stroke-width="8" />
          <rect x="210" y="210" width="130" height="130" rx="28" fill="none" stroke="white" stroke-width="8" />
          <!-- 黄块：实心 -->
          <rect x="210" y="60" width="130" height="130" rx="28" fill="white" transform="rotate(8 275 125)" />
          <!-- 星星：实心 -->
          <g transform="translate(275 125) rotate(15)">
            <path d="M0,-42 L12.3,-16.9 L39.9,-13 L19.7,6.7 L24.6,34.1 L0,20.5 L-24.6,34.1 L-19.7,6.7 L-39.9,-13 L-12.3,-16.9 Z" fill="white" />
          </g>
        </mask>

        <linearGradient id="glossGrad" x1="0" y1="0" x2="1" y2="0">
          <stop offset="0%"   stop-color="#fff" stop-opacity="0" />
          <stop offset="45%"  stop-color="#fff" stop-opacity="0" />
          <stop offset="50%"  stop-color="#fff" stop-opacity="0.85" />
          <stop offset="55%"  stop-color="#fff" stop-opacity="0" />
          <stop offset="100%" stop-color="#fff" stop-opacity="0" />
        </linearGradient>
      </defs>

      <!-- ===== 1. 四个方框从四面滑入 ===== -->

      <!-- 左上 -->
      <g class="part hollow hollow-tl">
        <rect x="60" y="60" width="130" height="130" rx="28" />
      </g>

      <!-- 左下 -->
      <g class="part hollow hollow-bl">
        <rect x="60" y="210" width="130" height="130" rx="28" />
      </g>

      <!-- 右下 -->
      <g class="part hollow hollow-br">
        <rect x="210" y="210" width="130" height="130" rx="28" />
      </g>


      <!-- ===== 2. 右上角方块渐变成黄色 ===== -->
      <g class="yellow-box">
        <rect x="210" y="60" width="130" height="130" rx="28" fill="#f5d327" transform="rotate(8 275 125)" />
      </g>

      <!-- ===== 3. 扣出星星 + 旋转 ===== -->
      <!-- 使用背景色 #0f1117 填充，视觉上等同于从黄色方块中挖空 -->
      <g class="star">
        <g transform="translate(275 125) rotate(15)">
          <path d="M0,-42 L12.3,-16.9 L39.9,-13 L19.7,6.7 L24.6,34.1 L0,20.5 L-24.6,34.1 L-19.7,6.7 L-39.9,-13 L-12.3,-16.9 Z" fill="#0f1117" />
        </g>
      </g>

      <!-- ===== 4. 塑封高光层 ===== -->
      <g mask="url(#logoMask)">
        <rect class="gloss" x="-200" y="-100" width="800" height="600" fill="url(#glossGrad)" />
      </g>

    </svg>
  </div>
</template>

<style scoped>
.splash {
  position: fixed;
  inset: 0;
  z-index: 9999;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #0f1117;
  transition: opacity 0.8s ease;
}

.splash.hide {
  opacity: 0;
  pointer-events: none;
}

.logo-svg {
  width: min(60vmin, 480px);
  height: auto;
  overflow: visible;
  transform-box: fill-box;
  transform-origin: center;
  animation: breathe 1.2s ease-in-out 2.6s forwards;
}

/* --- 基础方块样式 --- */
.hollow rect {
  fill: transparent;
  stroke: #ffffff;
  stroke-width: 8;
  stroke-linecap: round;
  stroke-linejoin: round;
}

/* 让所有空心方块都有描边绘制的效果 */
.hollow-tl rect, .hollow-bl rect, .hollow-br rect, .hollow-tr rect {
  stroke-dasharray: 800;
  stroke-dashoffset: 800;
}

/* --- 滑入动画 --- */
.hollow-tl { animation: flyInTL 0.8s cubic-bezier(0.2, 0.8, 0.2, 1) forwards; }
.hollow-bl { animation: flyInBL 0.8s cubic-bezier(0.2, 0.8, 0.2, 1) 0.1s forwards; }
.hollow-br { animation: flyInBR 0.8s cubic-bezier(0.2, 0.8, 0.2, 1) 0.2s forwards; }
.hollow-tr { animation: flyInTR 0.8s cubic-bezier(0.2, 0.8, 0.2, 1) 0.3s forwards; }

.hollow-tl rect { animation: draw 0.8s cubic-bezier(.45, 0, .25, 1) 0.2s forwards; }
.hollow-bl rect { animation: draw 0.8s cubic-bezier(.45, 0, .25, 1) 0.3s forwards; }
.hollow-br rect { animation: draw 0.8s cubic-bezier(.45, 0, .25, 1) 0.4s forwards; }
.hollow-tr rect { animation: draw 0.8s cubic-bezier(.45, 0, .25, 1) 0.5s forwards; }

@keyframes flyInTL {
  0%   { transform: translate(-80px, -80px); opacity: 0; }
  100% { transform: translate(0, 0); opacity: 1; }
}
@keyframes flyInBL {
  0%   { transform: translate(-80px, 80px); opacity: 0; }
  100% { transform: translate(0, 0); opacity: 1; }
}
@keyframes flyInBR {
  0%   { transform: translate(80px, 80px); opacity: 0; }
  100% { transform: translate(0, 0); opacity: 1; }
}
@keyframes flyInTR {
  0%   { transform: translate(80px, -80px); opacity: 0; }
  100% { transform: translate(0, 0); opacity: 1; }
}

@keyframes draw { to { stroke-dashoffset: 0; } }

/* --- 右上角变黄 --- */
.yellow-box {
  transform-box: fill-box;
  transform-origin: center;
  opacity: 0;
  /* 延迟到四个框就位后出现：0.3s(延迟) + 0.8s(滑动) = 1.1s 开始 */
  animation: fadeToYellow 0.6s ease-in-out 1.2s forwards;
}

@keyframes fadeToYellow {
  0%   { opacity: 0; transform: scale(0.95); }
  100% { opacity: 1; transform: scale(1); }
}

/* --- 抠出星星 + 旋转 --- */
.star {
  transform-box: fill-box;
  transform-origin: center;
  opacity: 0;
  /* 延迟到黄块出现后：1.2s + 0.6s = 1.8s 开始 */
  animation: popAndRotateStar 0.8s cubic-bezier(0.22, 1, 0.36, 1) 1.9s forwards;
}

@keyframes popAndRotateStar {
  0%   {
    opacity: 0;
    /* 初始状态：从黄块中心缩放，且不带旋转（因为内层 group 已经写了 15°，这里抵消掉或直接从 0 开始） */
    transform: scale(0) rotate(-60deg);
  }
  60%  {
    opacity: 1;
    transform: scale(1.08) rotate(5deg);
  }
  100% {
    opacity: 1;
    transform: scale(1) rotate(0deg);
  }
}

@keyframes breathe {
  0%   { transform: scale(1); }
  50%  { transform: scale(1.015); }
  100% { transform: scale(1); }
}

/* --- 塑封高光 --- */
.gloss {
  pointer-events: none;
  transform: translateX(-120%) skewX(-20deg);
  /* 在星星旋转完成后扫过：1.9s(开始) + 0.8s(星星) = 2.7s 开始扫光 */
  animation: sweep 1.4s cubic-bezier(0.4, 0, 0.2, 1) 2.8s forwards;
}

@keyframes sweep {
  0%   { transform: translateX(-120%) skewX(-20deg); }
  100% { transform: translateX(120%) skewX(-20deg); }
}
</style>