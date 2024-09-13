<template>
  <div class="container" v-if="userInfo">
    <div class="row">
      <div class="col-3">
        <div class="card" style="margin-top: 20px;">
          <div class="card-body">
            <img :src="userInfo.photo" alt="" style="width: 100%; margin-bottom: 10px;">
            <div class="container text-center">
              <div class="row">
                <div class="col">
                  <div class="info">
                    <span style="font-weight: bold;">粉丝</span>
                  </div>
                  <div class="number">{{ numFan }}</div>
                </div>
                <div class="col">
                  <div class="info">
                    <span style="font-weight: bold;">关注</span>
                  </div>
                  <div class="number">{{ numFollow }}</div>
                </div>
                <div class="col">
                  <div class="info">
                    <span style="font-weight: bold;">发帖</span>
                  </div>
                  <div class="number">{{ numBlog }}</div>
                </div>
              </div>
            </div>
            <div class="button-container">
              <button type="button" class="btn btn-outline-danger btn-sm" style="" @click="unFollow(userInfo)"
                v-if="check_follow(userInfo)">
                <font-awesome-icon icon="fa-solid fa-minus" />
                取消关注
              </button>
              <button type="button" class="btn btn-outline-success btn-sm" @click="addFollow(userInfo)" v-else>
                <font-awesome-icon icon="fa-solid fa-plus" />
                关注
              </button>
            </div>
          </div>
        </div>

        <!--关注列表-->
        <div class="card" style="margin-top: 10px; height: 28%;">
          <div class="card-header" style="height: 40px;">
            <span style="font-size: 130%;">
              <font-awesome-icon icon="fa-solid fa-eye" />
              他的关注
            </span> <!--给文本加上样式需要用span括起来-->
          </div>
          <div class="card-body" style="height: 100px; overflow-y: auto; margin-top: 0px; margin-bottom: 0px;">
            <table class="table table-sm table-hover">
              <tbody> <!--表格的内容体-->
                <tr v-for="follower of followers" :key="follower.id">
                  <td>
                    <div class="user-photo">
                      <img :src="follower.photo" alt="" style="width: 25px;">
                    </div>
                  </td>
                  <td @click="getUserInfo(follower)" style="cursor: pointer;">{{ follower.username }}</td>
                  <td style="text-align: end;">
                    <!-- <button type="button" class="btn btn-primary btn-sm" style="margin-right: 10px;" @click="getUserInfo(follower)">查看</button> -->
                    <button disabled type="button" class="btn btn-outline-secondary btn-sm"
                      v-if="follower.id == $store.state.account.id">我</button>
                    <button type="button" class="btn btn-outline-danger btn-sm" @click="unFollow(follower)"
                      v-else-if="check_follow(follower)">
                      <font-awesome-icon icon="fa-solid fa-minus" />
                      取关
                    </button>
                    <button type="button" class="btn btn-outline-success btn-sm" @click="addFollow(follower)" v-else>
                      <font-awesome-icon icon="fa-solid fa-plus" />
                      关注
                    </button> <!---->
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>

        <!--粉丝列表-->
        <div class="card" style="margin-top: 10px; height: 28%;">
          <div class="card-header" style="height: 40px;">
            <span style="font-size: 130%;">
              <font-awesome-icon icon="fa-regular fa-face-smile" />
              他的粉丝
            </span> <!--给文本加上样式需要用span括起来-->
          </div>
          <div class="card-body" style="height: 100px; overflow-y: auto; margin-top: 0px; margin-bottom: 0px;">
            <table class="table table-sm table-hover">
              <tbody> <!--表格的内容体-->
                <tr v-for="fan of fans" :key="fan.id">
                  <td>
                    <div class="user-photo">
                      <img :src="fan.photo" alt="" style="width: 25px;">
                    </div>
                  </td>
                  <td @click="getUserInfo(fan)" style="cursor: pointer;">{{ fan.username }}</td>
                  <td style="text-align: end;">
                    <!-- <button type="button" class="btn btn-primary btn-sm" style="margin-right: 10px;" @click="getUserInfo(fan)">查看</button> -->
                    <button disabled type="button" class="btn btn-outline-secondary btn-sm"
                      v-if="fan.id == $store.state.account.id">我</button>
                    <button type="button" class="btn btn-outline-danger btn-sm" @click="unFollow(fan)"
                      v-else-if="check_follow(fan)">
                      <font-awesome-icon icon="fa-solid fa-minus" />
                      取关
                    </button>
                    <button type="button" class="btn btn-outline-success btn-sm" @click="addFollow(fan)" v-else>
                      <font-awesome-icon icon="fa-solid fa-plus" />
                      关注
                    </button>
                  </td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>

      </div>

      <div class="col-9">
        <div class="card" style="margin-top: 20px;">
          <div class="card-header">
            <span style="font-size: 130%;">
              <font-awesome-icon icon="fa-solid fa-circle-user" />
              他的信息
            </span>
          </div>

          <div class="card-body">
            <div class="info"><font-awesome-icon icon="fa-solid fa-signature" />
              昵称：{{ userInfo.username }}
            </div>
            <div class="info"><font-awesome-icon icon="fa-regular fa-envelope" />
              邮箱：{{ userInfo.email }}
            </div>
          </div>

        </div>


        <div class="card" style="margin-top: 20px;">
          <div class="card-header">
            <span style="font-size: 130%;">
              <font-awesome-icon icon="fa-solid fa-list" />
              他的帖子
            </span> <!--给文本加上样式需要用span括起来-->
          </div>

          <div class="card-body" style="overflow-y: auto;">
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
                      </div>
                      <div class="col-3">
                        <div class="action" style="text-align: end;">
                          <button
                            v-show="$store.state.account.id == blog.authorId || $store.state.account.is_admin === 'true'"
                            type="button" class="btn icon-button btn-sm" data-bs-toggle="modal"
                            :data-bs-target="'#remove-blog-' + blog.id">
                            <font-awesome-icon icon="fa-solid fa-trash-can" />
                          </button> <!---->
                        </div>

                        <!--以下是 删除 的弹窗-->
                        <div class="modal fade" :id="'remove-blog-' + blog.id" tabindex="-1">
                          <div class="modal-dialog">
                            <div class="modal-content">
                              <div class="modal-header">
                                <h5 class="modal-title fs-5">警告</h5>
                                <button type="button" class="btn-close" data-bs-dismiss="modal"
                                  aria-label="Close"></button>
                              </div>
                              <div class="modal-body">
                                <p>确认要删除该博文吗？</p>
                              </div>
                              <div class="modal-footer">
                                <div class="error-message">{{ blog.error_message }}</div>
                                <button type="button" class="btn btn-primary" @click="removeBlog(blog)">确定删除</button>
                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal"
                                  @click="getBloglist">手滑了</button>
                              </div>
                            </div>
                          </div>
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
        </div>
      </div>
    </div>
  </div>
</template>

<script>

import { useStore } from 'vuex'
import { ref } from 'vue'
import $ from 'jquery'
import { Modal } from 'bootstrap/dist/js/bootstrap' // 用于输入完成后自动关闭悬浮窗
import router from '../../router/index'


export default {

  components: {

  },
  setup() {

    const store = useStore();

    const tags = ref([]);
    const blogs = ref([]);
    const followers = ref([]);
    const fans = ref([]);

    const numFollow = ref(null);
    const numFan = ref(null);
    const numBlog = ref(null);

    let userInfo = JSON.parse(localStorage.getItem("user_info")) || {};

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

    const getTaglist = () => {
      $.ajax({
        url: "http://127.0.0.1:3000/tag/getlist/",
        type: "get",
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        success(resp) {
          tags.value = resp;
        },
      })
    };
    getTaglist();

    const getBloglist = () => {
      $.ajax({
        url: "http://127.0.0.1:3000/blog/getlist/",
        type: "get",
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        data: {
          //tag:tagid,
          author_id: userInfo.id,
        },
        success(resp) {
          numBlog.value = JSON.parse(resp).numBlog;
          blogs.value = JSON.parse(resp).blogInfoList;
        },
      })
    };
    getBloglist(); //进来后先根据全局变量存的信息，刷新一遍列表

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

    const removeBlog = (blog) => {
      $.ajax({
        url: 'http://127.0.0.1:3000/blog/remove/',
        type: 'post',
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        data: {
          blog_id: blog.id,
        },
        success(resp) {
          if (resp.error_message === "success") {
            Modal.getInstance('#remove-blog-' + blog.id).hide(); //关闭悬浮窗
            getBloglist();
          } else {
            blog.error_message = resp.error_message;
          }
        }
      })
    };

    const followersList = () => {
      $.ajax({
        url: 'http://127.0.0.1:3000/friendship/followers/',
        type: 'get',
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        data: {
          user_id: userInfo.id,
        },
        success(resp) {
          numFollow.value = JSON.parse(resp).numFollow;
          followers.value = JSON.parse(resp).followers;
        }
      })
    };
    followersList();

    const fansList = () => {
      $.ajax({
        url: 'http://127.0.0.1:3000/friendship/fans/',
        type: 'get',
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        data: {
          follow_id: userInfo.id,
        },
        success(resp) {
          numFan.value = JSON.parse(resp).numFan;
          fans.value = JSON.parse(resp).fans;
        }
      })
    };
    fansList();

    const addFollow = (fan) => {
      $.ajax({
        url: 'http://127.0.0.1:3000/friendship/follow/',
        type: 'post',
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        async: false,
        data: {
          user_id: fan.id,
        },
        success(resp) {
          if (resp.error_message === "success") {
            fansList();
          }
        },
      })
    };

    const unFollow = (follower) => {
      $.ajax({
        url: 'http://127.0.0.1:3000/friendship/unfollow/',
        type: 'post',
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        async: false,
        data: {
          user_id: follower.id,
        },
        success(resp) {
          if (resp.error_message === "success") {
            fansList();
          }
        }
      })
    };

    const check_follow = (user) => {
      var flag = "";

      $.ajax({
        url: 'http://127.0.0.1:3000/friendship/follow/check/',
        type: 'get',
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        async: false, //ajax默认是异步操作（其后代码会立即执行，而不会等其回复），所以要改成同步，强行等到结果后再后续操作
        data: {
          follow_id: user.id,
        },
        success(resp) {
          flag = resp.has_followed;
        }
      })
      if (flag === 'true') {
        return true;
      }
      return false;
    };

    return {
      tags,
      blogs,
      followers,
      fans,

      numBlog,
      numFan,
      numFollow,

      userInfo,
      getUserInfo,

      getBloglist,
      removeBlog,
      readBlog,

      followersList,
      fansList,
      addFollow,
      unFollow,

      check_follow,
    }
  },
}
</script>

<style scoped>
div.user-photo>img {
  border-radius: 50%;
}

div.error-message {
  color: red;
}

div.button-container {
  text-align: center;
}
</style>