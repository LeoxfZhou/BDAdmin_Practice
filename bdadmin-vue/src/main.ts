/**
 * Vue 应用的入口文件。
 *
 * 功能:
 * 1. 创建 Vue 应用实例。
 * 2. 注册并配置插件，如 Pinia (状态管理)、Vue Router (路由)、Element Plus (UI 组件库)。
 * 3. 全局注册组件，如 Element Plus 的图标。
 * 4. 将 Vue 应用实例挂载到 `index.html` 中的 `#app` 元素上。
 *
 * 技术栈:
 * - Vue 3: 用于创建应用实例。
 * - Pinia: 用于状态管理。
 * - Vue Router: 用于客户端路由。
 * - Element Plus: UI 组件库。
 */

// 从 'vue' 导入 createApp 函数，用于创建 Vue 应用实例。
import { createApp } from 'vue'
// 从 'pinia' 导入 createPinia 函数，用于创建 Pinia 实例。
import { createPinia } from 'pinia'

// 导入根组件 App.vue。这是所有其他组件的父组件。
import App from './App.vue'
// 导入路由配置。
import router from './router'

// --- Element Plus ---
// 完整引入 Element Plus 组件库。
import ElementPlus from 'element-plus'
// 引入 Element Plus 的 CSS 样式文件。
import 'element-plus/dist/index.css'
// 引入 Element Plus 的所有图标组件。
import * as ElementPlusIconsVue from '@element-plus/icons-vue'


// 1. 创建 Vue 应用实例，并以 App 组件作为根组件。
const app = createApp(App)

// 2. 全局注册 Element Plus 图标组件。
// 遍历从 `@element-plus/icons-vue` 导入的所有图标对象，
// 并使用 `app.component()` 将它们一一注册为全局组件。
// 这样，在项目的任何组件中都可以直接使用这些图标，例如 `<el-icon-edit />`。
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
    app.component(key, component)
}

// 3. 注册插件。
// `app.use()` 是 Vue 用于安装插件的方法。
// 安装 Element Plus 插件。
app.use(ElementPlus)
// 创建并安装 Pinia 插件，使其对整个应用可用。
app.use(createPinia())
// 安装 Vue Router 插件，启用路由功能。
app.use(router)

// 4. 挂载应用。
// 将 Vue 应用实例挂载到 `index.html` 文件中 id 为 `app` 的 DOM 元素上。
// 从这一刻起，Vue 开始接管这个元素，并渲染整个应用。
app.mount('#app')
