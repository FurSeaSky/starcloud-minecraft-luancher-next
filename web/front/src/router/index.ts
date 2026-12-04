import { createRouter, createWebHashHistory } from 'vue-router'
import type { RouteRecordRaw } from 'vue-router'

/**
 * 路由即信息架构：五个一级目的地 + 开发者选项。
 * 开发者选项的演示页挂在它下面，而不是与一级目的地并列。
 */
const routes: RouteRecordRaw[] = [
  {
    path: '/',
    component: () => import('@/screens/MainScreen.vue'),
    children: []
  },
  { path: '/:pathMatch(.*)*', redirect: { name: '/' } },
]

const router = createRouter({
  history: createWebHashHistory(),
  routes,
})

export default router
