<template>
  <div class="blog">
      <div class="card" style="margin-top: 20px;">
        <div class="card-header">
          <span style="font-size: 130%;">{{ $store.state.blog.title }}</span> <!--给文本加上样式需要用span括起来-->
          <button type="button" class="btn btn-primary float-end" @click="click_exit_btn">
            返回
          </button>
        </div>

        <div class="card-body">
            <div class="tagname">{{ $store.state.blog.tag_name }}</div>
            <div class="author">{{ $store.state.blog.author_name }}</div>
            <div class="updatetime">{{ $store.state.blog.create_time }}</div>
            <div class="content">{{ $store.state.blog.content }}</div>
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
    const click_exit_btn = () => {
      router.push({name: 'bloglist'});
    };

    return {
      click_exit_btn,
    }
  }
}
</script>