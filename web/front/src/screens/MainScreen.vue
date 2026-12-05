<script setup lang="ts">
import { isLight,changeLight } from "@/assets/theme"

import {LsCapsuleNav, LsPill, LsSwitch} from "@/components";
import { useNavbar } from "@/composables/useNavbar";

const { navbarItems, activeNavKey } = useNavbar();

function onThemeChange(newVal: boolean) {
   changeLight(newVal);
}
</script>

<template>
  <div class="main-screen">
    <header class="main-screen-header">
      <span class="main-screen-header-title" id="main-screen-header-title">
        <LsPill>StarCloud</LsPill>
      </span>
      <span class="main-screen-header-navbar" id="main-screen-header-navbar">
        <LsCapsuleNav v-model:active="activeNavKey" :items="navbarItems" />
      </span>
      <span class="main-screen-header-toolbar" id="main-screen-header-toolbar">
        <LsSwitch v-model="isLight" label="主题" @change="onThemeChange" />
      </span>
      <span class="main-screen-header-account" id="main-screen-header-account">
      </span>
    </header>
  </div>
</template>
<style lang="css" scoped>
#main-screen-header-title{
  padding: 10px 0;
}
</style>
