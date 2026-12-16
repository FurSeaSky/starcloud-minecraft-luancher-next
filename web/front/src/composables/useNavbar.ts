// composables/useNavbar.ts
import { computed, ref } from "vue";
import type { LsNavItem } from "@/components";

export interface NavItemPath {
    key: string;
    path: string;
}

const navbarItems = ref<LsNavItem[]>([
    { key: "runGame", label: "运行", disabled: false },
    { key: "download", label: "下载", disabled: false },
    { key: "connect", label: "联机", disabled: false },
    { key: "settings", label: "设置", disabled: false },
    { key: "about", label: "关于", disabled: false },
]);

// 如果自定义路径，可存映射表；默认回退为 `/${item.key}`
const customPathMap = ref<Record<string, string>>({});

const navbarItemPaths = computed<NavItemPath[]>(() =>
    navbarItems.value.map((item) => ({
        key: item.key,
        path: customPathMap.value[item.key] ?? `/${item.key}`,
    }))
);

const activeNavKey = ref<string | null>("runGame");

export function useNavbar() {
    function registerNavItem(item: LsNavItem, path?: string) {
        if (path) {
            customPathMap.value[item.key] = path;
        }

        const index = navbarItems.value.findIndex((i) => i.key === item.key);
        if (index >= 0) {
            navbarItems.value[index] = { ...navbarItems.value[index], ...item };
        } else {
            navbarItems.value.push({ disabled: false, ...item });
        }
    }

    function removeNavItem(key: string) {
        navbarItems.value = navbarItems.value.filter((item) => item.key !== key);
        delete customPathMap.value[key];

        if (activeNavKey.value === key) {
            activeNavKey.value = navbarItems.value[0]?.key ?? null;
        }
    }

    function setNavItemDisable(key: string, isDisable: boolean) {
        const target = navbarItems.value.find((item) => item.key === key);
        if (target) {
            target.disabled = isDisable;
        }
    }

    function setDefaultActiveNavItem(key: string) {
        activeNavKey.value = key;
    }

    function getNavItemPath(key: string): string {
        return navbarItemPaths.value.find((item) => item.key === key)?.path ?? "";
    }

    return {
        navbarItems,
        navbarItemPaths,
        activeNavKey,
        registerNavItem,
        removeNavItem,
        setNavItemDisable,
        setDefaultActiveNavItem,
        getNavItemPath,
    };
}