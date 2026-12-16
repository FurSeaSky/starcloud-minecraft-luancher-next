/* ============================================================
   motion.ts · 动效库（TS）
   - 呼吸重置 / 进度条滞涩推进 / 动效开关 / 主题变化监听
   - 主题切换由 theme.ts 负责，本模块只通过 html.dark 感知
   ============================================================ */
/* ---------- 动效开关状态 ---------- */
let motionEnabled = true;
let themeObserver = null;
function applyMotionToDom() {
    const root = document.documentElement;
    root.classList.toggle('motion-off', !motionEnabled);
}
function persistMotion() {
    localStorage.setItem('motion', motionEnabled ? 'on' : 'off');
}
/* ---------- 监听主题变化，自动重置呼吸 ---------- */
function watchTheme() {
    const root = document.documentElement;
    let lastDark = root.classList.contains('dark');
    themeObserver = new MutationObserver(() => {
        const nowDark = root.classList.contains('dark');
        if (nowDark !== lastDark) {
            lastDark = nowDark;
            Motion.restartBreath();
        }
    });
    themeObserver.observe(root, {
        attributes: true,
        attributeFilter: ['class'],
    });
}
const Motion = {
    isLightStyle() {
        return !document.documentElement.classList.contains('dark');
    },
    setMotion(bool) {
        motionEnabled = !!bool;
        applyMotionToDom();
        persistMotion();
    },
    isMotionEnabled() {
        return motionEnabled;
    },
    restartBreath() {
        const root = document.documentElement;
        root.classList.add('motion-breath-reset');
        // 强制重排，让 animation: none 生效
        void document.body.offsetWidth;
        root.classList.remove('motion-breath-reset');
    },
    runProgress(target, options) {
        const opts = options ?? {};
        const fill = typeof target === 'string'
            ? document.querySelector(target)
            : target;
        if (!fill)
            return;
        const isDark = !this.isLightStyle();
        const move = isDark ? 400 : 300;
        const pause = isDark ? 120 : 60;
        const steps = opts.steps ?? [20, 40, 60, 80, 100];
        let i = 0;
        fill.style.transition = `width ${move}ms cubic-bezier(.4,0,.2,1)`;
        fill.style.width = '0%';
        const next = () => {
            if (i >= steps.length) {
                opts.onComplete?.();
                return;
            }
            fill.style.width = steps[i] + '%';
            opts.onProgress?.(steps[i], i);
            i++;
            setTimeout(next, move + pause);
        };
        setTimeout(next, 100);
    },
    mount(root) {
        const scope = root ?? document;
        scope
            .querySelectorAll('[data-motion-progress]')
            .forEach((el) => {
            const mountedEl = el;
            if (mountedEl.__motionMounted)
                return;
            mountedEl.__motionMounted = true;
            const trigger = el.querySelector('[data-motion-progress-trigger]') ?? el;
            trigger.addEventListener('click', () => {
                this.runProgress(el);
            });
        });
    },
};
/* ==========================================================
   自动初始化
   ========================================================== */
function init() {
    // 动效开关记忆
    const saved = localStorage.getItem('motion');
    if (saved === 'off')
        motionEnabled = false;
    else if (saved === 'on')
        motionEnabled = true;
    applyMotionToDom();
    watchTheme();
    Motion.mount();
}
if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', init);
}
else {
    init();
}
export default Motion;
