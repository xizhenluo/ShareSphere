<template>
  <div class="newblogs-list">
    <div class="card" style="margin-top: 20px; height: 740px;">
      <div class="card-header" style="height: 50px;">
        <span>
          <font-awesome-icon icon="fa-solid fa-bullseye" />
          动态广场
        </span>

        <span class="float-end">
          <button class="btn icon-button" @click="getFollowBlogList" v-if="is_filtered === false">
            <font-awesome-icon icon="fa-solid fa-toggle-off" size="2xl" />
          </button>
          <button class="btn icon-button" @click="getAllBlogList" v-if="is_filtered === true">
            <font-awesome-icon icon="fa-solid fa-toggle-on" style="color: #1686fe;" size="2xl" />
          </button>
          <span>只看关注</span>
        </span>

      </div>

      <div class="card-body" style="overflow-y: auto;">
        <table class="table table-striped table-hover">
          <tbody> <!--表格的内容体-->
            <tr v-for="blog of blogs" :key="blog.id">
              <td>
                <div class="row">
                  <div class="col-1" @click="getUserInfo(blog)" style="cursor: pointer;">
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
                    <div class="content" v-html="blog.content" style="height: 50px; overflow: hidden; margin-top: 10px;"></div>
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
                            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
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

</template>

<script>
import $ from 'jquery'
import { useStore } from 'vuex'
import { ref } from 'vue'
import router from '../../router/index'

export default {
  components: {
  },

  setup() {
    const store = useStore();

    const blogs = ref([]);
    const is_filtered = ref(false);

    const getAllBlogList = () => { //获取全体用户的博文
      $.ajax({
        url: 'http://127.0.0.1:3000/blog/getlist/',
        type: 'get',
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        data: {},
        success(resp) {
          blogs.value = JSON.parse(resp).blogInfoList;
          is_filtered.value = false;
        }
      })
    }
    getAllBlogList();

    const getFollowBlogList = () => { //获取关注用户的博文
      $.ajax({
        url: 'http://127.0.0.1:3000/blog/getfollowlist/',
        type: 'get',
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        success(resp) {
          blogs.value = JSON.parse(resp).blogInfoList;
          is_filtered.value = true;
        }
      })
    }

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

    const getUserInfo = (blog) => {
      if (blog.authorId == store.state.account.id) {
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
          user_id: blog.authorId,
        },
        success(resp) {
          if (resp.error_message === "success") {
            localStorage.setItem("user_info", JSON.stringify({
              id: blog.authorId,
              username: resp.username,
              photo: resp.photo,
              email: resp.email,
              is_admin: resp.is_admin,
            }));
            router.push({ name: 'userinfo' });
          }
        },
        error() {

        },
      })
    }

    return {
      blogs,
      is_filtered,
      getAllBlogList,
      getFollowBlogList,
      readBlog,
      getUserInfo,
    }
  }
}
</script>

<style scoped>
div.newblogs-list {
  width: 50vw;
  /* 60%的浏览器宽度 */
  /* 注意这是在css中，所以必须带分号; */
  height: 756px;
  margin: 30px auto;
  /* 距离上边距40px，auto左右居中 */
}
</style>