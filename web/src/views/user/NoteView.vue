<template>
    <div class="note">
        <div class="card" style="margin-top: 20px;">
          <div class="card-header">
            <span style="font-size: 130%;">{{ $store.state.noticeboard.title }}</span> <!--给文本加上样式需要用span括起来-->
            <button type="button" class="btn btn-primary float-end" @click="click_exit_btn">
              返回
            </button>
          </div>
  
          <div class="card-body">
              <div class="author">{{ $store.state.noticeboard.admin_name }}</div>
              <div class="createtime">{{ $store.state.noticeboard.createtime }}</div>
              <div class="content">{{ $store.state.noticeboard.content }}</div>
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
        router.push({name: 'noticeboard'});
      };

      return {
        click_exit_btn,
      }
    }
}
</script>