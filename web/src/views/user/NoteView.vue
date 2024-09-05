<template>
    <div class="note" v-if="noticeInfo">
        <div class="card" style="margin-top: 20px;">
          <div class="card-header">
            <span style="font-size: 130%;">{{ noticeInfo.title }}</span> <!--给文本加上样式需要用span括起来-->
            <button type="button" class="btn btn-primary float-end" @click="click_exit_btn">
              返回
            </button>
          </div>
  
          <div class="card-body">
              <div class="author">{{ noticeInfo.admin_name }}</div>
              <div class="createtime">{{ noticeInfo.createtime }}</div>
              <div class="content">{{ noticeInfo.content }}</div>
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

      let noticeInfo = JSON.parse(localStorage.getItem("notice_info")) || {};

      const click_exit_btn = () => {
        router.push({name: 'noticeboard'});
      };

      return {
        noticeInfo,
        click_exit_btn,
      }
    }
}
</script>

<style scoped>
div.note {
    width: 80vw; /* 60%的浏览器宽度 */ /* 注意这是在css中，所以必须带分号; */
    height: 70vh;
    margin: 30px auto; /* 距离上边距40px，auto左右居中 */
  }
</style>