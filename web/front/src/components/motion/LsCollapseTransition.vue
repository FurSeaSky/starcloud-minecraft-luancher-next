<script setup lang="ts">
/**
 * LsCollapseTransition · 高度过渡
 * 展开收起。
 */
</script>

<template>
  <Transition
    name="ls-ct"
    enter-active-class="ls-ct-active"
    leave-active-class="ls-ct-active"
    enter-from-class="ls-ct-from"
    leave-to-class="ls-ct-from"
  >
    <slot />
  </Transition>
</template>

<style scoped>
.ls-ct-active { transition: height .25s ease, opacity .25s ease; overflow: hidden; }
.ls-ct-from { height: 0 !important; opacity: 0; }
</style>