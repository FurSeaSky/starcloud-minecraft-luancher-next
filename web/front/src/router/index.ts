import { createRouter, createWebHashHistory } from "vue-router";
import type { RouteRecordRaw } from "vue-router";

const routes: RouteRecordRaw[] = [
    {
        path: "/",
        name: "root",
        component: () => import("@/screens/MainScreen.vue"),
        children: [
            {
                path: "developer",
                name: "developer",
                component: () => import("@/views/DeveloperView.vue"),
                children: [
                    {
                        path: "demoIndex",
                        name: "developer-demo",
                        component: () => import("@/views/demo/DemoIndex.vue"),
                    },
                    {
                        path: "demo/:name",
                        name: "developer-demo-page",
                        component: () => import("@/views/demo/DemoPage.vue"),
                    },
                ],
            },
        ],
    },
    { path: "/:pathMatch(.*)*", redirect: "/" },
];

const router = createRouter({
    history: createWebHashHistory(),
    routes,
});

export default router;