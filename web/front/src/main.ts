import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import '@/assets/theme.css'
import '@/assets/motion.css'
import '@/assets/shell.css'
// 副作用导入：theme.ts 在模块加载时把已存偏好应用到 <html>，否则深色模式永远不生效
import '@/assets/theme'
import '@/assets/motion'

createApp(App).use(router).mount('#app')
