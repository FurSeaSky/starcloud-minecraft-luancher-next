/**
 * Demo 组件注册表
 * name 为路由参数（kebab-case），与组件一一对应。
 */
export type DemoGroup =
  | 'base'
  | 'data'
  | 'feedback'
  | 'navigation'
  | 'overlay'
  | 'layout'
  | 'motion'
  | 'a11y'
  | 'system'

export interface DemoMeta {
  name: string
  zh: string
  en: string
  group: DemoGroup
}

export const DEMO_GROUPS: Array<{ key: string; zh: string }> = [
  { key: 'base', zh: '基础' },
  { key: 'data', zh: '数据' },
  { key: 'feedback', zh: '反馈' },
  { key: 'navigation', zh: '导航' },
  { key: 'overlay', zh: '浮层' },
  { key: 'layout', zh: '布局' },
  { key: 'motion', zh: '动效' },
  { key: 'a11y', zh: '无障碍' },
  { key: 'system', zh: '系统' },
]

export const DEMO_LIST: DemoMeta[] = [
  { name: 'ls-button', zh: '按钮', en: 'Button', group: 'base' },
  { name: 'ls-pill-button', zh: '胶囊按钮', en: 'Pill Button', group: 'base' },
  { name: 'ls-card', zh: '卡片', en: 'Card', group: 'base' },
  { name: 'ls-text', zh: '文字', en: 'Text', group: 'base' },
  { name: 'ls-badge', zh: '徽章', en: 'Badge', group: 'base' },
  { name: 'ls-pill', zh: '胶囊', en: 'Pill', group: 'base' },
  { name: 'ls-input', zh: '输入框', en: 'Input', group: 'base' },
  { name: 'ls-list', zh: '列表', en: 'List', group: 'data' },
  { name: 'ls-select', zh: '下拉列表', en: 'Select', group: 'data' },
  { name: 'ls-breadcrumb', zh: '面包屑', en: 'Breadcrumb', group: 'data' },
  { name: 'ls-tree', zh: '树', en: 'Tree', group: 'data' },
  { name: 'ls-selection-list', zh: '选择列表', en: 'Selection List', group: 'data' },
  { name: 'ls-progress-bar', zh: '进度条', en: 'Progress Bar', group: 'feedback' },
  { name: 'ls-bond-bar', zh: '关系色带', en: 'Bond Bar', group: 'feedback' },
  { name: 'ls-dialog', zh: '弹窗', en: 'Dialog', group: 'feedback' },
  { name: 'ls-message', zh: '浮层消息', en: 'Message', group: 'feedback' },
  { name: 'ls-nav-bar', zh: '四边导航栏', en: 'Nav Bar', group: 'navigation' },
  { name: 'ls-capsule-nav', zh: '胶囊导航栏', en: 'Capsule Nav', group: 'navigation' },
  { name: 'ls-dynamic-island-nav', zh: '灵动岛导航栏', en: 'Dynamic Island Nav', group: 'navigation' },

  /* —— 反馈与状态（补充） —— */
  { name: 'ls-toast-stack', zh: '多提示堆叠', en: 'ToastStack', group: 'feedback' },
  { name: 'ls-progress-toast', zh: '带进度提示', en: 'ProgressToast', group: 'feedback' },
  { name: 'ls-alert', zh: '行内警告条', en: 'Alert', group: 'feedback' },
  { name: 'ls-banner-alert', zh: '全局告警条', en: 'BannerAlert', group: 'feedback' },
  { name: 'ls-confirm', zh: '二次确认弹窗', en: 'Confirm', group: 'feedback' },
  { name: 'ls-prompt-dialog', zh: '输入确认框', en: 'PromptDialog', group: 'feedback' },
  { name: 'ls-drawer-confirm', zh: '抽屉确认', en: 'DrawerConfirm', group: 'feedback' },
  { name: 'ls-notification', zh: '角落通知', en: 'Notification', group: 'feedback' },
  { name: 'ls-notification-center', zh: '通知中心', en: 'NotificationCenter', group: 'feedback' },
  { name: 'ls-loading-bar', zh: '顶部进度条', en: 'LoadingBar', group: 'feedback' },
  { name: 'ls-spinner', zh: '加载动画', en: 'Spinner', group: 'feedback' },
  { name: 'ls-loading-overlay', zh: '加载遮罩', en: 'LoadingOverlay', group: 'feedback' },
  { name: 'ls-empty-state', zh: '空状态', en: 'EmptyState', group: 'feedback' },
  { name: 'ls-error-boundary', zh: '错误边界', en: 'ErrorBoundary', group: 'feedback' },
  { name: 'ls-success-check', zh: '成功勾选', en: 'SuccessCheck', group: 'feedback' },
  { name: 'ls-error-cross', zh: '失败叉号', en: 'ErrorCross', group: 'feedback' },
  { name: 'ls-health-indicator', zh: '健康指示', en: 'HealthIndicator', group: 'feedback' },
  { name: 'ls-reaction-bar', zh: '表情反应栏', en: 'ReactionBar', group: 'feedback' },
  { name: 'ls-feedback-form', zh: '反馈表单', en: 'FeedbackForm', group: 'feedback' },
  { name: 'ls-survey-form', zh: '问卷表单', en: 'SurveyForm', group: 'feedback' },
  { name: 'ls-nps-gauge', zh: 'NPS 仪表', en: 'NpsGauge', group: 'feedback' },

  /* —— 浮层与菜单 —— */
  { name: 'ls-popover', zh: '悬浮浮层', en: 'Popover', group: 'overlay' },
  { name: 'ls-tooltip', zh: '文字提示', en: 'Tooltip', group: 'overlay' },
  { name: 'ls-dropdown', zh: '下拉菜单', en: 'Dropdown', group: 'overlay' },
  { name: 'ls-context-menu', zh: '右键菜单', en: 'ContextMenu', group: 'overlay' },
  { name: 'ls-popover-card', zh: '浮层卡片', en: 'PopoverCard', group: 'overlay' },
  { name: 'ls-popconfirm', zh: '锚定确认', en: 'Popconfirm', group: 'overlay' },
  { name: 'ls-coach-mark', zh: '引导高亮', en: 'CoachMark', group: 'overlay' },
  { name: 'ls-tour', zh: '分步引导', en: 'Tour', group: 'overlay' },
  { name: 'ls-dock', zh: '停靠栏', en: 'Dock', group: 'overlay' },
  { name: 'ls-menu-overlay', zh: '底部菜单', en: 'MenuOverlay', group: 'overlay' },
  { name: 'ls-action-sheet', zh: '动作面板', en: 'ActionSheet', group: 'overlay' },
  { name: 'ls-drawer', zh: '抽屉', en: 'Drawer', group: 'overlay' },
  { name: 'ls-inspector', zh: '属性面板', en: 'Inspector', group: 'overlay' },
  { name: 'ls-side-panel', zh: '侧边面板', en: 'SidePanel', group: 'overlay' },

  /* —— 布局与容器 —— */
  { name: 'ls-row', zh: '栅格行', en: 'Row', group: 'layout' },
  { name: 'ls-col', zh: '栅格列', en: 'Col', group: 'layout' },
  { name: 'ls-grid', zh: '网格容器', en: 'Grid', group: 'layout' },
  { name: 'ls-space', zh: '间距容器', en: 'Space', group: 'layout' },
  { name: 'ls-flex', zh: 'Flex 容器', en: 'Flex', group: 'layout' },
  { name: 'ls-container', zh: '宽度容器', en: 'Container', group: 'layout' },
  { name: 'ls-center', zh: '居中容器', en: 'Center', group: 'layout' },
  { name: 'ls-spacer', zh: '弹性占位', en: 'Spacer', group: 'layout' },
  { name: 'ls-aspect-ratio', zh: '宽高比容器', en: 'AspectRatio', group: 'layout' },
  { name: 'ls-box', zh: '通用盒子', en: 'Box', group: 'layout' },
  { name: 'ls-bleed', zh: '出血容器', en: 'Bleed', group: 'layout' },
  { name: 'ls-split-pane', zh: '分栏', en: 'SplitPane', group: 'layout' },
  { name: 'ls-resizable', zh: '拖拽调整', en: 'Resizable', group: 'layout' },
  { name: 'ls-scrollbar', zh: '滚动区域', en: 'Scrollbar', group: 'layout' },
  { name: 'ls-safe-area', zh: '安全区', en: 'SafeArea', group: 'layout' },
  { name: 'ls-section', zh: '区块容器', en: 'Section', group: 'layout' },
  { name: 'ls-panel', zh: '面板容器', en: 'Panel', group: 'layout' },
  { name: 'ls-page-header', zh: '页头', en: 'PageHeader', group: 'layout' },
  { name: 'ls-page-footer', zh: '页脚操作栏', en: 'PageFooter', group: 'layout' },
  { name: 'ls-sticky-header', zh: '吸顶头部', en: 'StickyHeader', group: 'layout' },
  { name: 'ls-layout', zh: '整体布局', en: 'Layout', group: 'layout' },
  { name: 'ls-accordion-panel', zh: '可折叠面板组', en: 'AccordionPanel', group: 'layout' },
  { name: 'ls-overlay', zh: '遮罩层', en: 'Overlay', group: 'layout' },
  { name: 'ls-portal', zh: '传送门', en: 'Portal', group: 'layout' },

  /* —— 动效与交互 —— */
  { name: 'ls-transition', zh: '过渡封装', en: 'Transition', group: 'motion' },
  { name: 'ls-collapse-transition', zh: '高度过渡', en: 'CollapseTransition', group: 'motion' },
  { name: 'ls-count-to', zh: '数字递增', en: 'CountTo', group: 'motion' },
  { name: 'ls-carousel', zh: '轮播', en: 'Carousel', group: 'motion' },
  { name: 'ls-marquee', zh: '跑马灯', en: 'Marquee', group: 'motion' },
  { name: 'ls-drag', zh: '拖拽', en: 'Drag', group: 'motion' },
  { name: 'ls-sortable', zh: '拖拽排序', en: 'Sortable', group: 'motion' },
  { name: 'ls-long-press', zh: '长按', en: 'LongPress', group: 'motion' },
  { name: 'ls-pull-to-refresh', zh: '下拉刷新', en: 'PullToRefresh', group: 'motion' },
  { name: 'ls-infinite-scroll', zh: '无限滚动', en: 'InfiniteScroll', group: 'motion' },
  { name: 'ls-swipe-action', zh: '滑动操作', en: 'SwipeAction', group: 'motion' },
  { name: 'ls-pinch-zoom', zh: '双指缩放', en: 'PinchZoom', group: 'motion' },
  { name: 'ls-ripple', zh: '水波纹', en: 'Ripple', group: 'motion' },
  { name: 'ls-shake', zh: '抖动', en: 'Shake', group: 'motion' },
  { name: 'ls-pulse', zh: '脉冲', en: 'Pulse', group: 'motion' },
  { name: 'ls-bounce', zh: '弹跳', en: 'Bounce', group: 'motion' },
  { name: 'ls-typewriter', zh: '打字机', en: 'Typewriter', group: 'motion' },
  { name: 'ls-confetti', zh: '撒花', en: 'Confetti', group: 'motion' },
  { name: 'ls-lottie', zh: 'Lottie 动画', en: 'Lottie', group: 'motion' },
  { name: 'ls-stagger', zh: '依次入场', en: 'Stagger', group: 'motion' },
  { name: 'ls-parallax', zh: '视差', en: 'Parallax', group: 'motion' },
  { name: 'ls-reveal-on-scroll', zh: '滚动显隐', en: 'RevealOnScroll', group: 'motion' },
  { name: 'ls-scroll-progress', zh: '滚动进度', en: 'ScrollProgress', group: 'motion' },
  { name: 'ls-motion', zh: '动效编排', en: 'Motion', group: 'motion' },
  { name: 'ls-animate-presence', zh: '存在动画', en: 'AnimatePresence', group: 'motion' },
  { name: 'ls-shared-transition', zh: '共享过渡', en: 'SharedTransition', group: 'motion' },

  /* —— 可访问性与国际化 —— */
  { name: 'ls-visually-hidden', zh: '视觉隐藏', en: 'VisuallyHidden', group: 'a11y' },
  { name: 'ls-focus-trap', zh: '焦点锁定', en: 'FocusTrap', group: 'a11y' },
  { name: 'ls-focus-ring', zh: '焦点环', en: 'FocusRing', group: 'a11y' },
  { name: 'ls-live-region', zh: '动态播报', en: 'LiveRegion', group: 'a11y' },
  { name: 'ls-aria-label', zh: '语义标签', en: 'AriaLabel', group: 'a11y' },
  { name: 'ls-i18n-provider', zh: '国际化上下文', en: 'I18nProvider', group: 'a11y' },
  { name: 'ls-trans', zh: '翻译占位', en: 'Trans', group: 'a11y' },
  { name: 'ls-locale-date', zh: '本地化日期', en: 'LocaleDate', group: 'a11y' },
  { name: 'ls-locale-number', zh: '本地化数字', en: 'LocaleNumber', group: 'a11y' },
  { name: 'ls-direction-provider', zh: '方向上下文', en: 'DirectionProvider', group: 'a11y' },
  { name: 'ls-theme-provider', zh: '主题上下文', en: 'ThemeProvider', group: 'a11y' },

  /* —— 系统与工具 —— */
  { name: 'ls-suspense', zh: '异步占位', en: 'Suspense', group: 'system' },
  { name: 'ls-lazy-load', zh: '懒加载', en: 'LazyLoad', group: 'system' },
  { name: 'ls-intersection-observer', zh: '可见性监听', en: 'IntersectionObserver', group: 'system' },
  { name: 'ls-resize-observer', zh: '尺寸监听', en: 'ResizeObserver', group: 'system' },
  { name: 'ls-clipboard', zh: '剪贴板', en: 'Clipboard', group: 'system' },
  { name: 'ls-qr-code-scanner', zh: '扫码', en: 'QrCodeScanner', group: 'system' },
  { name: 'ls-barcode-scanner', zh: '条码扫描', en: 'BarcodeScanner', group: 'system' },
  { name: 'ls-geo-location', zh: '定位', en: 'GeoLocation', group: 'system' },
  { name: 'ls-permission-gate', zh: '权限控制', en: 'PermissionGate', group: 'system' },
  { name: 'ls-auth-guard', zh: '登录守卫', en: 'AuthGuard', group: 'system' },
  { name: 'ls-feature-flag', zh: '特性开关', en: 'FeatureFlag', group: 'system' },
  { name: 'ls-experiment', zh: 'A/B 实验', en: 'Experiment', group: 'system' },
  { name: 'ls-error-logger', zh: '错误上报', en: 'ErrorLogger', group: 'system' },
  { name: 'ls-analytics', zh: '埋点', en: 'Analytics', group: 'system' },
  { name: 'ls-hotkey', zh: '快捷键', en: 'Hotkey', group: 'system' },
  { name: 'ls-command', zh: '命令注册', en: 'Command', group: 'system' },
  { name: 'ls-undo-redo', zh: '撤销重做', en: 'UndoRedo', group: 'system' },
  { name: 'ls-history-panel', zh: '历史面板', en: 'HistoryPanel', group: 'system' },
  { name: 'ls-version-badge', zh: '版本标记', en: 'VersionBadge', group: 'system' },
  { name: 'ls-changelog', zh: '更新日志', en: 'Changelog', group: 'system' },
  { name: 'ls-fullscreen', zh: '全屏', en: 'Fullscreen', group: 'system' },
]

/** sections 懒加载映射：name → 动态组件加载器 */
const files = import.meta.glob('./sections/*Demo.vue')

export function sectionLoader(name: string): (() => Promise<unknown>) | undefined {
  const stem = name
    .replace(/^ls-/, '')
    .split('-')
    .map(s => s.charAt(0).toUpperCase() + s.slice(1))
    .join('')
  const loader = files[`./sections/${stem}Demo.vue`]
  return loader as (() => Promise<unknown>) | undefined
}