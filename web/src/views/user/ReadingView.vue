<template>
  <div class="blog" v-if="blogInfo">
      <div class="card" style="margin-top: 20px;">
        <div class="card-header">
          <span style="font-size: 130%;">{{ blogInfo.title }}</span> <!--给文本加上样式需要用span括起来-->
          <button type="button" class="btn btn-primary float-end" @click="click_exit_btn">
            返回
          </button>
        </div>

        <div class="card-body">
            <div class="tagname">{{ blogInfo.tag_name }}</div>
            <div class="author">{{ blogInfo.author_name }}</div>
            <div class="updatetime">{{ blogInfo.create_time }}</div>
            <div class="content">{{ blogInfo.content }}</div>
        </div>
      </div>
  </div>
</template>

<script>

import router from '../../router/index'

export default {
  components: {
      
  },

  setup() {

    const blogInfo = JSON.parse(localStorage.getItem("blog_info")) || {};

    const click_exit_btn = () => {
      router.back();
    };

    return {
      blogInfo,
      click_exit_btn,
    }
  }
}
</script>