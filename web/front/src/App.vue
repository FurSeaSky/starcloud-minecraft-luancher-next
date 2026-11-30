<script setup lang="ts">
import SplashScreen from "@/screens/SplashScreen.vue";
import {ref} from 'vue';
import MainScreen from "@/screens/MainScreen.vue";
const showSplash = ref(true)
</script>

<template>
  <SplashScreen v-if="showSplash" @appSplashFinish="showSplash = false"/>
  <Transition name="fade">
    <MainScreen v-if="!showSplash" />
  </Transition>
</template>