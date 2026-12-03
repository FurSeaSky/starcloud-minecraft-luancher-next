<script setup lang="ts">
import { ref } from 'vue'
import SplashScreen from '@/screens/SplashScreen.vue'

const showSplash = ref(true)
</script>

<template>
  <SplashScreen v-if="showSplash" @appSplashFinish="showSplash = false" />
  <Transition name="fade">
    <RouterView v-if="!showSplash" />
  </Transition>
</template>
