/**
 * Demo 组件注册表
 * name 为路由参数（kebab-case），与组件一一对应。
 */
export interface DemoMeta {
  name: string
  zh: string
  en: string
  group: 'base' | 'data' | 'feedback' | 'navigation'
}

export const DEMO_GROUPS: Array<{ key: string; zh: string }> = [
  { key: 'base', zh: '基础' },
  { key: 'data', zh: '数据' },
  { key: 'feedback', zh: '反馈' },
  { key: 'navigation', zh: '导航' },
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
