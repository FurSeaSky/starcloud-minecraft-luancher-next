<script setup lang="ts">
import { LsCard, LsState, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">色带来源</LsText>
    <LsCard title="side 色带（默认）">
      左侧竖向色带继承状态容器的 --side，随倾诉/包容变化。
    </LsCard>
    <LsCard title="gold 色带" accent="gold">
      金色功能版色带，用于需要强调的卡片。
    </LsCard>
    <LsCard accent="none">
      无色带卡片——只有边框与投影，交给内容自己说话。
    </LsCard>

    <LsText variant="h3">双侧对照</LsText>
    <div class="sec-duo">
      <LsState side="speak" class="sec-state">
        <LsCard title="倾诉 · speak">
          卡片处在倾诉状态容器中。
        </LsCard>
      </LsState>
      <LsState side="hold" class="sec-state">
        <LsCard title="包容 · hold">
          同一张卡片处在包容状态容器中。
        </LsCard>
      </LsState>
    </div>
  </div>
</template>
