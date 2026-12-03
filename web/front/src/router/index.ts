import { createRouter, createWebHashHistory } from 'vue-router'
import type { RouteRecordRaw } from 'vue-router'

const routes: RouteRecordRaw[] = [
    {
        path: '/',
        name: 'home',
        component: () => import('@/screens/MainScreen.vue'),
    },
    {
        path: '/demo',
        name: 'demo-index',
        component: () => import('@/views/demo/DemoIndex.vue'),
    },
    {
        path: '/demo/:name',
        name: 'demo-page',
        component: () => import('@/views/demo/DemoPage.vue'),
    },
]

const router = createRouter({
    history: createWebHashHistory(),
    routes,
})

export default router