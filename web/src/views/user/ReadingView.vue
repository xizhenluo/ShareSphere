<template>
  <div class="blog" v-if="blogInfo">
      <div class="card" style="margin-top: 20px;">
        <div class="card-header">
          <button type="button" class="btn btn-primary float-end" @click="click_exit_btn">
            返回
          </button>
        </div>

        <div class="card-body">
            <div class="title" style="text-align: center">
              <span style="font-size: 130%; font-weight: bold;">{{ blogInfo.title }}</span> <!--给文本加上样式需要用span括起来-->
            </div>
            <div class="infomation"  style="text-align: center">
              <span style="font-size: 80%; font-weight: lighter; text-align: center;">
                分类：{{ blogInfo.tag_name }} 更新于：{{ blogInfo.create_time }} 作者：{{ blogInfo.author_name }}
              </span>
            </div>
            
            
            <div class="content">{{ blogInfo.content }}</div>

            <div class="button-container">
              <button class="btn icon-button btn-sm" @click="undoLikeBlog" v-if="check_like()"> <!--为什么此处必须有括号？因为在v-if中，即使调用无参函数也要有括号，这样才是拿其返回值作为控制；否则，就是拿函数名本身的引用作为控制，一般会导致恒为true-->
                <font-awesome-icon icon="fa-solid fa-thumbs-up" style="color: #FFD43B; margin-right: 10px;" size="xl"/>
              </button>
              <button :disabled="check_dislike()" class="btn ico-button btn-sm" @click="likeBlog" v-else>
                <font-awesome-icon :aria-disabled="check_dislike()" icon="fa-regular fa-thumbs-up" style="margin-right: 10px;" size="xl"/>
              </button>
              <a>{{ likes }}</a>

              <button class="btn icon-button btn-sm" @click="undoDislikeBlog" v-if="check_dislike()">
                <font-awesome-icon icon="fa-solid fa-thumbs-down" style="color: #ff0000; margin-right: 10px; " size="xl"/>
              </button>
              <button :disabled="check_like()" class="btn icon-button btn-sm" @click="dislikeBlog" v-else>
                <font-awesome-icon :aria-disabled="check_like()" icon="fa-regular fa-thumbs-down" style="margin-right: 10px;" size="xl"/>
              </button>
              <a>{{ dislikes }}</a>
            </div>
            
            
            
        </div>
      </div>
  </div>
</template>

<script>

import { useStore } from 'vuex'
import router from '../../router/index'
import $ from 'jquery'
import { ref } from 'vue';

export default {
  components: {
      
  },

  setup() {
    const store = useStore();

    const blogInfo = JSON.parse(localStorage.getItem("blog_info")) || {};
    const likes = ref(null);
    const dislikes = ref(null);
    likes.value = blogInfo.likes;
    dislikes.value = blogInfo.dislikes;

    const click_exit_btn = () => {
      router.back();
    };

    const getBlogInfo = () => {
      $.ajax({
          url: "http://127.0.0.1:3000/blog/info/",
          type: "get",
          headers: {
              Authorization: "Bearer " + store.state.account.token,
          },
          async: false,
          data: {
              blog_id: blogInfo.id,
          },
          success(resp) {
              if (resp.error_message === "success") {
                  localStorage.setItem("blog_info", JSON.stringify({
                      id: blogInfo.id,
                      author_id: resp.author_id,
                      author_name: resp.author_name,
                      title: resp.title,
                      tag_name: resp.tag_name,
                      content: resp.content,
                      create_time: resp.create_time,
                      update_time: resp.update_time,
                      likes: resp.likes,
                      dislikes: resp.dislikes,
                  }));
                  likes.value = resp.likes;
                  dislikes.value = resp.dislikes;
              }
          },
          error() {
          },
      })
    }

    const likeBlog = () => {
      $.ajax({
        url: 'http://127.0.0.1:3000/blog/like/',
        type: 'post',
        headers: {
            Authorization: "Bearer " + store.state.account.token,
        },
        async: false,
        data: {
          blog_id: blogInfo.id,
        },
        success(resp) {
          if (resp.error_message === "success") {
            getBlogInfo();
          }
        }
      })
    }

    const dislikeBlog = () => {
      $.ajax({
        url: 'http://127.0.0.1:3000/blog/dislike/',
        type: 'post',
        headers: {
            Authorization: "Bearer " + store.state.account.token,
        },
        async: false,
        data: {
          blog_id: blogInfo.id,
        },
        success(resp) {
          if (resp.error_message === "success") {
            getBlogInfo();
          }
        }
      })
    }

    const undoLikeBlog = () => {
      $.ajax({
        url: 'http://127.0.0.1:3000/blog/undolike/',
        type: 'post',
        headers: {
            Authorization: "Bearer " + store.state.account.token,
        },
        async: false,
        data: {
          blog_id: blogInfo.id,
        },
        success(resp) {
          if (resp.error_message === "success") {
            getBlogInfo();
          }
        }
      })
    }

    const undoDislikeBlog = () => {
      $.ajax({
        url: 'http://127.0.0.1:3000/blog/undodislike/',
        type: 'post',
        headers: {
            Authorization: "Bearer " + store.state.account.token,
        },
        async: false,
        data: {
          blog_id: blogInfo.id,
        },
        success(resp) {
          if (resp.error_message === "success") {
            getBlogInfo();
          }
        }
      })
    }

    const check_like = () => {
      var flag = "";
      $.ajax({
        url: 'http://127.0.0.1:3000/blog/like/check/',
        type: 'get',
        headers: {
            Authorization: "Bearer " + store.state.account.token,
        },
        async: false,
        data: {
          blog_id: blogInfo.id,
        },
        success(resp) {
          if (resp.error_message === "success") {
            flag = resp.has_liked;
          }
        }
      })
      if (flag === 'true') {
        return true;
      }
      return false;
    }

    const check_dislike = () => {
      var flag = "";
      $.ajax({
        url: 'http://127.0.0.1:3000/blog/dislike/check/',
        type: 'get',
        headers: {
            Authorization: "Bearer " + store.state.account.token,
        },
        async: false,
        data: {
          blog_id: blogInfo.id,
        },
        success(resp) {
          if (resp.error_message === "success") {
            flag = resp.has_disliked;
          }
        }
      })
      if (flag === 'true') {
        return true;
      }
      return false;
    }

    return {
      likes,
      dislikes,
      blogInfo,
      click_exit_btn,
      likeBlog,
      undoLikeBlog,
      dislikeBlog,
      undoDislikeBlog,
      check_like,
      check_dislike,
    }
  }
}
</script>

<style scoped>
div.blog {
    width: 80vw; /* 60%的浏览器宽度 */ /* 注意这是在css中，所以必须带分号; */
    height: 70vh;
    margin: 30px auto; /* 距离上边距40px，auto左右居中 */
  }

  div.button-container {
    text-align: end;
  }
</style>