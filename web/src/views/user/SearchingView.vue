<template>
  <div class="search-list">
    <div class="card" style="margin-top: 20px; height: 740px;">
      <div class="card-body">
        <ul class="nav justify-content-center" role="tablist" style="width: 100%; background-color: black;">
          <li class="nav-item"> <!--公告-->
            <a href="#notes" class="nav-link" data-bs-toggle="tab" :class="{ active: activeTab === 0 }"
              @click="setActiveTab(0), search_notes()">
              <font-awesome-icon :icon="activeTab === 0 ? ['fas', 'comment'] : ['far', 'comment']"
                :style="activeTab === 0 ? { color: '#95ec69' } : { color: '#ffffff' }" />
              公告
            </a>

          </li>

          <li class="nav-item"> <!--帖子-->
            <a href="#blogs" class="nav-link" data-bs-toggle="tab" :class="{ active: activeTab === 1 }"
              @click="setActiveTab(1), search_blogs()">
              <font-awesome-icon :icon="activeTab === 1 ? ['fas', 'eye'] : ['far', 'eye']"
                :style="activeTab === 1 ? { color: '#95ec69' } : { color: '#ffffff' }" />
              帖子
            </a>
          </li>

          <li class="nav-item"> <!--用户-->
            <a href="#users" class="nav-link" data-bs-toggle="tab" :class="{ active: activeTab === 2 }"
              @click="setActiveTab(2), search_users()">
              <font-awesome-icon :icon="activeTab === 2 ? ['fas', 'smile'] : ['far', 'smile']"
                :style="activeTab === 2 ? { color: '#95ec69' } : { color: '#ffffff' }" />
              用户
            </a>
          </li>

        </ul>
        <div class="tab-content">

          <!-- 公告列表，展示头像、昵称、标题、内容、时间 -->
          <div class="container tab-pane fade" id="notes" style="margin-top: 10px; overflow-y: auto; height: 600px">
            <table class="table table-sm table-hover table-borderless table-active-bg">
              <tbody>
                <tr v-for="note of notes" :key="note.id">
                  <td>
                    <div class="row">
                      <div class="col-1">
                        <img :src="note.authorPhoto" alt="" style="width: 60px;">
                      </div>
                      <div class="col-11" @click="getNoticeInfo(note)" style="cursor: pointer;">
                        <div class="title" style="margin-top: 5px;">
                          <span style="font-weight: bold; margin-left: 10px;">{{ note.title }}</span>
                        </div>
                        <div class="otherinfo" style="margin-top: 5px;">
                          <span>{{ note.authorName }}</span>
                          <span style="font-weight: lighter; margin-left: 10px;">{{ note.createTime }}</span>
                        </div>
                      </div>
                    </div>

                  </td>
                </tr>
              </tbody>
            </table>
          </div>

          <!-- 帖子列表，展示头像、昵称、标题、标签、内容、时间、赞踩、收藏、评论、阅读数 -->
          <div class="container tab-pane fade" id="blogs" style="margin-top: 10px; overflow-y: auto; height: 600px;">
            <table class="table table-striped table-hover">
              <tbody> <!--表格的内容体-->
                <tr v-for="blog of blogs" :key="blog.id">
                  <td>
                    <div class="row">
                      <div class="col-1">
                        <img :src="blog.authorPhoto" alt="" style="width: 60px;">
                      </div>
                      <div class="col-8" @click="readBlog(blog)" style="cursor: pointer;">
                        <div class="title" style="margin-top: 5px;">
                          <span class="badge rounded-pill text-bg-info">{{ blog.tagName }}</span>
                          <span style="font-weight: bold; margin-left: 10px;">{{ blog.title }}</span>
                        </div>
                        <div class="otherinfo" style="margin-top: 5px;">
                          <span>{{ blog.authorName }}</span>
                          <span style="font-weight: lighter; margin-left: 10px;">{{ blog.updateTime }}</span>
                          <font-awesome-icon icon="fa-regular fa-eye" style="margin-left: 10px;" />
                          {{ blog.numSeens }}
                        </div>
                        <div class="content" v-html="blog.content"
                          style="height: 50px; overflow: hidden; margin-top: 10px;"></div>
                      </div>
                      <div class="col-3">
                        <div class="action" style="text-align: end;">
                        </div>

                        <div class="statistic" style="text-align: end;">
                          <font-awesome-icon icon="fa-regular fa-thumbs-up" style="margin-right: 10px;" />{{
                            blog.numLikes }}
                          <font-awesome-icon icon="fa-regular fa-thumbs-down" style="margin-right: 10px;" />{{
                            blog.numDislikes }}
                          <font-awesome-icon icon="fa-regular fa-star" style="margin-right: 10px;" />{{
                            blog.numCollects }}
                        </div>
                      </div>
                    </div>

                  </td>
                </tr>
              </tbody>
            </table>
          </div>

          <!--用户列表，展示头像、昵称、身份-->
          <div class="container tab-pane fade" id="users" style="margin-top: 10px; overflow-y: auto; height: 600px">
            <table class="table table-hover table-borderless">
              <tbody>
                <tr v-for="user of users" :key="user.id" @click="getUserInfo(user)"
                  style="height: 20px; cursor: pointer;">
                  <td>
                    <div class="row">
                      <div class="col-1">
                        <img :src="user.photo" alt="" style="width: 60px;">
                      </div>
                      <div class="col-11">
                        <div class="title" style="margin-top: 5px;">
                          <span style="font-weight: bold; margin-left: 10px;">{{ user.username }}</span>
                        </div>
                        <div class="otherinfo" style="margin-top: 5px;">
                          <span style="margin-left: 10px;">{{ user.identity }}</span>
                        </div>
                      </div>
                    </div>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>

        </div>
      </div>

    </div>
  </div>
</template>

<script>

import $ from 'jquery'
import { ref } from 'vue'
import router from '../../router/index'
import { useStore } from 'vuex'

export default {
  components: {
  },

  data() {
    return {
      activeTab: 0,
    }
  },
  methods: {
    setActiveTab(index) {
      this.activeTab = index;
    },
  },

  setup() {
    const store = useStore();

    const notes = ref([]);
    const blogs = ref([]);
    const users = ref([]);

    const keyword = ref('');

    const search_notes = () => {
      keyword.value = localStorage.getItem("keyword");
      $.ajax({
        url: 'http://127.0.0.1:3000/search/notes/',
        type: 'get',
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        data: {
          keyword: keyword.value,
        },
        success(resp) {
          notes.value = JSON.parse(resp);
        }
      })
    }
    search_notes();

    const search_blogs = () => {
      keyword.value = localStorage.getItem("keyword");
      $.ajax({
        url: 'http://127.0.0.1:3000/search/blogs/',
        type: 'get',
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        data: {
          keyword: keyword.value,
        },
        success(resp) {
          blogs.value = JSON.parse(resp);
        }
      })
    }

    const search_users = () => {
      keyword.value = localStorage.getItem("keyword");
      $.ajax({
        url: 'http://127.0.0.1:3000/search/users/',
        type: 'get',
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        data: {
          keyword: keyword.value,
        },
        success(resp) {
          users.value = JSON.parse(resp);
        }
      })
    }

    const getUserInfo = (user) => {
      if (user.id == store.state.account.id) {
        router.push({ name: 'info' });
        return;
      }
      $.ajax({
        url: "http://127.0.0.1:3000/user/info/",
        type: "get",
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        data: {
          user_id: user.id,
        },
        success(resp) {
          if (resp.error_message === "success") {
            localStorage.setItem("user_info", JSON.stringify({
              id: user.id,
              username: resp.username,
              photo: resp.photo,
              email: resp.email,
              is_admin: resp.is_admin,
            }));
            router.go(0);
          }
        },
        error() {
        },
      })
    }

    const getNoticeInfo = (note) => {
      $.ajax({
        url: 'http://127.0.0.1:3000/noticeboard/info/',
        type: 'get',
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        data: {
          notice_id: note.id,
        },
        success(resp) {
          if (resp.error_message === "success") {
            localStorage.setItem("notice_info", JSON.stringify({
              id: note.id,
              title: resp.title,
              content: resp.content,
              admin_name: resp.admin_name,
              create_time: resp.create_time,
            }))
            router.push({ name: "note" });
          }
        },
      })
    };

    const readBlog = (blog) => {
      $.ajax({
        url: "http://127.0.0.1:3000/blog/read/",
        type: "get",
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        data: {
          blog_id: blog.id,
        },
        success(resp) {
          if (resp.error_message === "success") {
            localStorage.setItem("blog_info", JSON.stringify({
              id: blog.id,
              author_id: resp.author_id,
              author_name: resp.author_name,
              title: resp.title,
              tag_name: resp.tag_name,
              content: resp.content,
              create_time: resp.create_time,
              update_time: resp.update_time,
              likes: resp.likes,
              dislikes: resp.dislikes,
              collects: resp.collects,
              seens: resp.seens,
            }));
            router.push({ name: 'read' });
          }
        },
        error() {
        },
      })
    }

    return {
      notes,
      blogs,
      users,

      search_notes,
      search_blogs,
      search_users,

      getUserInfo,
      getNoticeInfo,
      readBlog,
    }
  }
}
</script>

<style scoped>
div.search-list {
  width: 50vw;
  /* 60%的浏览器宽度 */
  /* 注意这是在css中，所以必须带分号; */
  height: 70vh;
  margin: 30px auto;
  /* 距离上边距40px，auto左右居中 */
}
</style>