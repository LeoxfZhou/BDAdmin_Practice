/**
 * Vite 配置文件。
 *
 * 功能:
 * 这个文件用于配置 Vite 构建工具的行为。Vite 是一个现代化的前端构建工具，
 * 以其极快的开发服务器启动速度和高效的模块热更新（HMR）而闻名。
 * 在这里，我们可以配置插件、路径别名、代理服务器、构建输出等。
 *
 * 技术栈:
 * - Vite: 前端构建工具。
 * - TypeScript: 为 JavaScript 添加了类型系统，增强了代码的可维护性和健壮性。
 * - Node.js modules: 使用了 Node.js 内置的 `url` 模块来处理文件路径。
 */

import { fileURLToPath, URL } from 'node:url'

import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue' // 引入官方的 Vue 插件
import vueDevTools from 'vite-plugin-vue-devtools' // 引入 Vue 开发者工具插件

// Vite 的配置函数，它提供了类型提示，使得配置过程更安全、更方便。
export default defineConfig({
  /**
   * `plugins` 数组用于配置 Vite 在构建过程中使用的插件。
   */
  plugins: [
    /**
     * `@vitejs/plugin-vue`
     * 这是必须的插件，用于让 Vite 能够理解和编译 `.vue` 单文件组件 (SFC)。
     */
    vue(),
    
    /**
     * `vite-plugin-vue-devtools`
     * 一个非常有用的插件，它在浏览器中嵌入了一个类似于浏览器开发者工具的面板，
     * 专门用于调试 Vue 应用，可以查看组件树、性能、路由等信息。
     */
    vueDevTools(),
  ],

  /**
   * `resolve` 对象用于配置模块解析相关的选项。
   */
  resolve: {
    /**
     * `alias` 用于创建路径别名。
     * 这使得在代码中导入模块时可以使用更短、更清晰的路径，而不用写一长串的 `../../...`。
     */
    alias: {
      /**
       * 这里定义了一个别名 `@`，它指向项目的 `src` 目录。
       * `import.meta.url` 是一个 ES 模块特性，表示当前模块的 URL。
       * `new URL('./src', import.meta.url)` 创建一个相对于当前配置文件路径的 `src` 目录的 URL。
       * `fileURLToPath` 将这个 URL 转换为平台相关的文件系统绝对路径。
       *
       * 这样配置后，在项目的任何地方，我们都可以使用 `import Component from '@/components/MyComponent.vue'`
       * 来代替 `import Component from './components/MyComponent.vue'` 或 `../components/MyComponent.vue`。
       */
      '@': fileURLToPath(new URL('./src', import.meta.url))
    }
  },

  /**
   * 可以在这里添加其他配置，例如服务器代理：
   * server: {
   *   proxy: {
   *     // 将所有 /api 开头的请求代理到后端的 http://localhost:8080
   *     '/api': {
   *       target: 'http://localhost:8080',
   *       changeOrigin: true,
   *       rewrite: (path) => path.replace(/^\/api/, '') // 可以选择性地重写路径
   *     }
   *   }
   * }
   */
})
