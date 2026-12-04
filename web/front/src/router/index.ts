import { createRouter, createWebHashHistory } from 'vue-router'
import type { RouteRecordRaw } from 'vue-router'
import { useDevMode } from '@/composables/useDevMode'

/**
 * 路由即信息架构：五个一级目的地 + 开发者选项。
 * 开发者选项的演示页挂在它下面，而不是与一级目的地并列。
 */
const routes: RouteRecordRaw[] = [
  {
    path: '/',
    component: () => import('@/screens/MainScreen.vue'),
    children: [
      { path: '', redirect: { name: 'launch' } },
      {
        path: 'launch',
        name: 'launch',
        component: () => import('@/views/launch/LaunchView.vue'),
      },
      {
        path: 'download',
        name: 'download',
        component: () => import('@/views/download/DownloadView.vue'),
      },
      {
        path: 'multiplayer',
        name: 'multiplayer',
        component: () => import('@/views/multiplayer/MultiplayerView.vue'),
      },
      {
        path: 'settings',
        name: 'settings',
        component: () => import('@/views/settings/SettingsView.vue'),
      },
      {
        path: 'about',
        name: 'about',
        component: () => import('@/views/about/AboutView.vue'),
      },
      {
        path: 'developer',
        name: 'developer',
        component: () => import('@/views/developer/DeveloperView.vue'),
        meta: { dev: true },
      },
      {
        path: 'developer/demo',
        name: 'developer-demo',
        component: () => import('@/views/demo/DemoIndex.vue'),
        meta: { dev: true },
      },
      {
        path: 'developer/demo/:name',
        name: 'developer-demo-page',
        component: () => import('@/views/demo/DemoPage.vue'),
        meta: { dev: true },
      },
    ],
  },
  { path: '/:pathMatch(.*)*', redirect: { name: 'launch' } },
]

const router = createRouter({
  history: createWebHashHistory(),
  routes,
})

/** 未解锁时直接把开发者路由打回启动页，避免地址栏越过 UI 直接访问 */
router.beforeEach((to) => {
  if (!to.meta.dev) return true
  return useDevMode().unlocked.value ? true : { name: 'launch' }
})

export default router
