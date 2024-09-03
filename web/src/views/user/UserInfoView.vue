<template>
  <div class="container" v-if="userInfo">
      <div class="row">
          <div class="col-3">
              <div class="card" style="margin-top: 20px;">
                  <div class="card-body">
                      <img :src="userInfo.photo" alt="" style="width: 100%;">
                      <div class="info">粉丝数：</div>
                      <div class="info">获赞数：</div>
                      <div class="info">发帖数：</div>

                  </div>
              </div>

              <!--关注列表-->
              <div class="card" style="margin-top: 20px;">
                <div class="card-header">
                  <span style="font-size: 130%;">他的关注</span> <!--给文本加上样式需要用span括起来-->
                </div>
                <div class="card-body">
                  <table class="table table-striped table-hover">
                        <tbody> <!--表格的内容体-->
                            <tr v-for="follower of followers" :key="follower.id">
                                <td>
                                  <div class="user-photo">
                                    <img :src="follower.photo" alt="" style="width: 25px;">
                                  </div>
                                </td>
                                <td>{{ follower.username }}</td>
                                <td>
                                    <button type="button" class="btn btn-primary" style="margin-right: 10px;" @click="getUserInfo(follower)">查看</button>
                                    <button type="button" class="btn btn-danger" @click="unFollow(follower)">取关</button> <!---->
                                </td>
                            </tr>
                        </tbody> 
                    </table> 
                </div>
              </div>

              <!--粉丝列表-->
              <div class="card" style="margin-top: 20px;">
                <div class="card-header">
                  <span style="font-size: 130%;">他的粉丝</span> <!--给文本加上样式需要用span括起来-->
                </div>
                <div class="card-body">
                  <table class="table table-striped table-hover">
                        <tbody> <!--表格的内容体-->
                            <tr v-for="fan of fans" :key="fan.id">
                                <td>
                                  <div class="user-photo">
                                    <img :src="fan.photo" alt="" style="width: 25px;">
                                  </div>
                                </td>
                                <td>{{ fan.username }}</td>
                                <td>
                                    <button type="button" class="btn btn-primary" style="margin-right: 10px;" @click="getUserInfo(fan)">查看</button>
                                    <button type="button" class="btn btn-danger" @click="addFollow(fan)">回关</button> <!--需要改进，因为互关的时候这里应该显示“已关注”-->
                                </td>
                            </tr>
                        </tbody> 
                    </table> 
                </div>
              </div>

          </div>

          <div class="col-9">
            <div class="card" style="margin-top: 20px;" >
                  <div class="card-header">
                    <span style="font-size: 130%;">他的信息</span>
                  </div>
                    
                  <div class="card-body">
                    <div class="info">昵称：{{ userInfo.username }}</div>
                    <div class="info">邮箱：{{ userInfo.email }}</div> 
                  </div>

              </div>


              <div class="card" style="margin-top: 20px;">
                <div class="card-header">
                  <span style="font-size: 130%;">他的帖子</span> <!--给文本加上样式需要用span括起来-->
                </div>

                <div class="card-body">
                    <table class="table table-striped table-hover">
                        <thead> <!--表格的表头-->
                            <tr>
                                <th>标题</th>
                                <th>发帖时间</th>
                                <th>修改时间</th>
                                <th>操作</th>
                            </tr>
                        </thead>
                        <tbody> <!--表格的内容体-->
                            <tr v-for="blog of blogs" :key="blog.id">
                                <td>{{ blog.title }}</td>
                                <td>{{ blog.createTime }}</td>
                                <td>{{ blog.updateTime }}</td>
                                <td>
                                    <button type="button" class="btn btn-primary" style="margin-right: 10px;" @click="getBlogInfo(blog)">查看</button>
                                    <button v-if="$store.state.account.id == blog.authorId" type="button" class="btn btn-danger" data-bs-toggle="modal" :data-bs-target="'#remove-blog-' + blog.id">
                                      删除
                                    </button> <!---->

                                    <!--以下是 删除 的弹窗-->
                                    <div class="modal fade" :id = "'remove-blog-' + blog.id" tabindex="-1">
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
                                            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal" @click="getBloglist">手滑了</button>
                                          </div>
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

      let userInfo = JSON.parse(localStorage.getItem("user_info")) || {};

      const getUserInfo = (user) => {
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
            blogs.value = resp;
          },
        })
      };
      getBloglist(); //进来后先根据全局变量存的信息，刷新一遍列表

      const getBlogInfo = (blog) => {
        $.ajax({
                url: "http://127.0.0.1:3000/blog/info/",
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
                        }));
                        router.push({name: 'read'});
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
            followers.value = resp;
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
            fans.value = resp;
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
          data: {
              user_id: fan.id,
          },
          success(resp) {
            if (resp.error_message === "success") {
              followersList();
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
          data: {
              user_id: follower.id,
          },
          success(resp) {
            if (resp.error_message === "success") {
              followersList();
            }
          }
        })
      };      

      return {
        tags,
        blogs,
        followers,
        fans,

        userInfo,
        getUserInfo,

        getBloglist,
        removeBlog,
        getBlogInfo,

        followersList,
        fansList,
        addFollow,
        unFollow,
      }
    },
  }
</script>

<style scoped>
div.error-message {
    color: red;
}
</style>