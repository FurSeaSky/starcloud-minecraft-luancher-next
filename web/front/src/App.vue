<script setup lang="ts">
import { ref } from 'vue'
import SplashScreen from '@/screens/SplashScreen.vue'
import MainScreen from "@/screens/MainScreen.vue";

/**
 * 应用骨架只做两件事：闪屏遮挡、壳层渲染。
 * 壳层由路由的根记录提供（见 router/index.ts），所以这里用 RouterView 而不是直挂组件。
 */
const showSplash = ref(true)
</script>

<template>
  <SplashScreen v-if="showSplash" @appSplashFinish="showSplash = false" />
  <Transition name="fade">
    <MainScreen v-if="!showSplash" />
  </Transition>
</template>

<style>
/* 闪屏退场用单独过渡，不与页面切换共用时间常数 */
.fade-enter-active { transition: opacity .3s var(--motion-ease, ease); }
.fade-enter-from { opacity: 0; }
</style>
