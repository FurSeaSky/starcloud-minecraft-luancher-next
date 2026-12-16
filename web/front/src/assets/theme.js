// theme.ts
import { ref, watch } from 'vue';
/* ---------- 状态：模块级，天然单例 ---------- */
const isLight = ref(true);
/* ---------- 副作用：模块顶层只跑一次 ---------- */
function applyToDom(light) {
    const root = document.documentElement;
    root.classList.toggle('dark', !light);
    // 呼吸重置
    root.classList.add('motion-breath-reset');
    void document.body.offsetWidth;
    root.classList.remove('motion-breath-reset');
}
// 初始值：localStorage > 系统偏好
;
(function initTheme() {
    const saved = localStorage.getItem('theme');
    if (saved === 'dark')
        isLight.value = false;
    else if (saved === 'light')
        isLight.value = true;
    else
        isLight.value = !window.matchMedia('(prefers-color-scheme: dark)').matches;
    applyToDom(isLight.value); // 立刻同步，避免闪烁
})();
// 变化时同步 DOM + 存储
watch(isLight, (val) => {
    applyToDom(val);
    localStorage.setItem('theme', val ? 'light' : 'dark');
});
/* ---------- 对外 API ---------- */
export function changeLight(bool) {
    isLight.value = !!bool;
}
export function isLightStyle() {
    return isLight.value;
}
export { isLight };
/* ---------- 可选：Vue 插件，把 API 挂到 globalProperties ---------- */
export const themePlugin = {
    install(app) {
        app.config.globalProperties.$theme = { changeLight, isLightStyle, isLight };
        app.provide(ThemeKey, { isLight, changeLight, isLightStyle });
    }
};
export const ThemeKey = globalThis.Symbol('theme');
