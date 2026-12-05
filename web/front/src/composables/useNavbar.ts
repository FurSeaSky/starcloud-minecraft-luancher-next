// composables/useNavbar.ts
import { ref } from "vue";
import type { LsNavItem } from "@/components";

const navbarItems = ref<LsNavItem[]>([
    { key: "runGame", label: "运行", disabled: false },
    { key: "download", label: "下载", disabled: false },
    { key: "connect", label: "联机", disabled: false },
    { key: "settings", label: "设置", disabled: false },
    { key: "about", label: "关于", disabled: false },
]);

const activeNavKey = ref<string | null>("runGame");

export function useNavbar() {
    function registerNavItem(item: LsNavItem) {
        const index = navbarItems.value.findIndex((i) => i.key === item.key);
        if (index >= 0) {
            navbarItems.value[index] = { ...navbarItems.value[index], ...item };
        } else {
            navbarItems.value.push({ disabled: false, ...item });
        }
    }

    // 移除动态添加的导航项（例如关闭开发者选项时）
    function removeNavItem(key: string) {
        navbarItems.value = navbarItems.value.filter((item) => item.key !== key);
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

    return {
        navbarItems,
        activeNavKey,
        registerNavItem,
        removeNavItem,
        setNavItemDisable,
        setDefaultActiveNavItem,
    };
}