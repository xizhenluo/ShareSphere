<template>
  <div class="note" v-if="noticeInfo">
    <div class="card" style="margin-top: 20px;">
      <div class="card-header">
        <button type="button" class="btn float-end" @click="click_exit_btn">
          <font-awesome-icon icon="fa-solid fa-backward" />
        </button>
      </div>

      <div class="card-body">
        <div class="title" style="text-align: center">
          <span style="font-size: 130%; font-weight: bold;">{{ noticeInfo.title }}</span> <!--给文本加上样式需要用span括起来-->
        </div>
        <div class="infomation" style="text-align: center">
          <span style="font-size: 80%; font-weight: lighter; text-align: center;">
            发布于：{{ noticeInfo.createtime }} 作者：{{ noticeInfo.admin_name }}
          </span>
        </div>
        <div class="content" v-html="noticeInfo.content"></div>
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
      router.go(-1);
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
  width: 80vw;
  /* 60%的浏览器宽度 */
  /* 注意这是在css中，所以必须带分号; */
  height: 70vh;
  margin: 30px auto;
  /* 距离上边距40px，auto左右居中 */
}
</style>