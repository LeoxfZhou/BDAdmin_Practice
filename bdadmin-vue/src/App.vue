<!--
  文件作用:
  这是 Vue 应用的根组件 (Root Component)。它是所有页面和组件的顶层容器。
  通常，它的模板中只包含一个 `<router-view />`，用于显示当前路由匹配到的组件。
  也可以在这里放置一些在所有页面都保持不变的元素，比如全局的通知组件等。
-->
<template>
  <!--
    通常会给根元素一个 id 或 class，方便设置全局样式。
    这里的 #app 与 public/index.html 中的挂载点 #app 是不同的。
    一个是挂载点，一个是 Vue 组件的根元素。
  -->
  <div id="app">
    <!--
      <router-view /> 是 Vue Router 提供的核心组件。
      功能:
      它是一个占位符，Vue Router 会根据当前浏览器的 URL，
      找到匹配的路由规则，并将对应的组件渲染在这个位置。
      当用户在应用中导航时（例如，从 /login 切换到 /home），
      <router-view /> 中显示的内容就会动态地更新为新页面的组件。
      技术栈: Vue Router
    -->
    <router-view />
  </div>
</template>

<!--
  这个 App.vue 文件没有 <script> 和 <style> 块，
  因为它只是一个简单的容器，没有自己的逻辑和样式。
  全局样式通常在单独的 .css 或 .less 文件中定义，并在 main.ts 中引入。
-->
