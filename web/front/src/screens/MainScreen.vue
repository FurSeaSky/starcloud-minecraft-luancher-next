<script setup lang="ts">
import { watch } from "vue";
import { useRoute, useRouter } from "vue-router";
import { isLight, changeLight } from "@/assets/theme";
import { LsCapsuleNav, LsPill, LsSwitch } from "@/components";
import { useNavbar } from "@/composables/useNavbar";

const router = useRouter();
const route = useRoute();
const { navbarItems, navbarItemPaths, activeNavKey, getNavItemPath } = useNavbar();

function onThemeChange(newVal: boolean) {
  changeLight(newVal);
}

watch(activeNavKey, (newKey) => {
  if (!newKey) return;
  const targetPath = getNavItemPath(newKey);
  if (targetPath && route.path !== targetPath) {
    router.push(targetPath);
  }
});

watch(
  () => route.path,
  (newPath) => {
    const matched = navbarItemPaths.value.find((item) => item.path === newPath);
    if (matched && activeNavKey.value !== matched.key) {
      activeNavKey.value = matched.key;
    }
  },
  { immediate: true }
);
</script>

<template>
  <div class="main-screen">
    <header class="main-screen-header">
      <div class="main-screen-header-title" id="main-screen-header-title">
        <LsPill>StarCloud</LsPill>
      </div>
      <nav class="main-screen-header-navbar" id="main-screen-header-navbar">
        <LsCapsuleNav v-model:active="activeNavKey" :items="navbarItems" />
      </nav>
      <div class="main-screen-header-toolbar" id="main-screen-header-toolbar">
        <LsSwitch v-model="isLight" label="主题" @change="onThemeChange" />
      </div>
      <div class="main-screen-header-account" id="main-screen-header-account" />
    </header>
    <main class="main-screen-body">
      <router-view />
    </main>
  </div>
</template>

<style lang="css" scoped>
.main-screen {
  height: 100vh;
  display: flex;
  flex-direction: column;
}

.main-screen-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  padding: 0 20px;
}

#main-screen-header-title {
  padding: 10px 0;
}

.main-screen-header-toolbar {
  display: flex;
  align-items: center;
  gap: 12px;
}

.main-screen-body {
  flex: 1;
  min-height: 0;
  overflow-y: auto;
}
</style>