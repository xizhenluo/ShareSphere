<template>
  <NavBar />
  <router-view/>
</template>

<script>
  import NavBar from '@/components/NavBar.vue'
  import "bootstrap/dist/css/bootstrap.min.css" // 导入bootstrap的依赖
  import "bootstrap/dist/js/bootstrap"

  export default {
    components: {
      NavBar,
    },

    setup() {
      
    },
  };
</script>

<style>
body {
  background-image: url("@/assets/images/background.png"); /* @表示/src目录 */
  background-size: cover; /* 设置100%填充 */
}
</style>
