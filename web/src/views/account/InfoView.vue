<template>
  <div class="container">
      <div class="row">
          <div class="col-3">
              <div class="card" style="margin-top: 20px;">
                  <div class="card-body">
                      <img :src="$store.state.account.photo" alt="" style="width: 100%;">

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

                  </div>
              </div>


              <!--关注列表-->
              <div class="card" style="margin-top: 20px; height: 30%;">
                <div class="card-header">
                  <span style="font-size: 130%;">我的关注</span> <!--给文本加上样式需要用span括起来-->
                </div>
                <div class="card-body">
                  <div data-bs-spy="scroll" data-bs-root-margin="0px 0px -40%" data-bs-smooth-scroll="true" class="scrollspy-example bg-body-tertiary p-3 rounded-2" tabindex="0">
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
                                    <button type="button" class="btn btn-primary btn-sm" style="margin-right: 10px;" @click="getUserInfo(follower)">查看</button>
                                    <button type="button" class="btn btn-danger btn-sm" @click="unFollow(follower)">取关</button> <!---->
                                </td>
                            </tr>
                        </tbody> 
                    </table> 
                  </div>
                  
                </div>
              </div>

              <!--粉丝列表-->
              <div class="card" style="margin-top: 20px;">
                <div class="card-header">
                  <span style="font-size: 130%;">我的粉丝</span> <!--给文本加上样式需要用span括起来-->
                </div>
                <div class="card-body">
                  <div data-bs-spy="scroll" data-bs-target="#navbar-example2" data-bs-root-margin="0px 0px -40%" data-bs-smooth-scroll="true" class="scrollspy-example bg-body-tertiary p-3 rounded-2" tabindex="0">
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
                                  <button type="button" class="btn btn-primary btn-sm" style="margin-right: 10px;" @click="getUserInfo(fan)">查看</button>
                                  <button type="button" class="btn btn-danger btn-sm" @click="unFollow(fan)" v-if="check_follow(fan)">取关</button>
                                  <button type="button" class="btn btn-success btn-sm" @click="addFollow(fan)" v-else>回关</button>
                              </td>
                          </tr>
                      </tbody> 
                    </table>
                  </div>
                   
                </div>
              </div>



          </div>

          <div class="col-9">
            <div class="card" style="margin-top: 20px;">
                  <div class="card-header">
                    <span style="font-size: 130%;">我的信息</span>
                    <button type="button" class="btn btn-primary float-end" data-bs-toggle="modal" data-bs-target="#update-info">修改信息</button>
                    <button type="button" class="btn btn-success float-end" style="margin-right: 20px;" data-bs-toggle="modal" data-bs-target="#update-password">修改密码</button>

                    <div class="modal fade" id="update-info" tabindex="-1">
                    <div class="modal-dialog modal-xl">
                        <div class="modal-content">
                        <div class="modal-header">
                            <h1 class="modal-title fs-5">修改个人信息</h1>
                            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                        </div>
                        <div class="modal-body">
                            <div class="mb-3">
                                <label for="update-username" class="form-label">昵称</label>
                                <input v-model="info.username" type="text" class="form-control" id="update-username" placeholder="请输入新的昵称">
                            </div>
                            <div class="mb-3">
                                <label for="update-photo" class="form-label">头像</label>
                                <input v-model="info.photo" type="text" class="form-control" id="update-photo" placeholder="请上传新的头像">
                            </div>
                            <div class="mb-3">
                                <label for="update-email" class="form-label">邮箱</label>
                                <input v-model="info.email" type="email" class="form-control" id="update-email" placeholder="请输入新的邮箱">
                            </div>
                        </div>
                        <div class="modal-footer">
                            <div class="error-message">{{ info.error_message }}</div>
                            <button type="button" class="btn btn-primary" @click="updateInfo(info)">确认修改</button>
                            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal" @click="getInfo">取消</button> <!--取消按钮绑定刷新函数，否则即使取消，前端也会留下修改草稿-->
                        </div>
                        </div>
                    </div>
                    </div>

                    <div class="modal fade" id="update-password" tabindex="-1">
                    <div class="modal-dialog">
                        <div class="modal-content">
                        <div class="modal-header">
                            <h1 class="modal-title fs-5">修改密码</h1>
                            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                        </div>
                        <div class="modal-body">
                            <div class="mb-3">
                                <label for="update-password" class="form-label">新密码</label>
                                <input v-model="info.password" type="password" class="form-control" id="update-password" placeholder="请输入新的密码">
                            </div>
                            <div class="mb-3">
                                <label for="update-confirmPassword" class="form-label">确认密码</label>
                                <input v-model="info.confirmPassword" type="password" class="form-control" id="update-confirmPassword" placeholder="请再次输入密码">
                            </div>
                        </div>
                        <div class="modal-footer">
                            <div class="error-message">{{ info.error_message }}</div>
                            <button type="button" class="btn btn-primary" @click="updatePassword(info)">确认修改</button>
                            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal" @click="getInfo">取消</button> <!--取消按钮绑定刷新函数，否则即使取消，前端也会留下修改草稿-->
                        </div>
                        </div>
                    </div>
                    </div>

                  </div>
                    
                  <div class="card-body">
                    <div class="info">昵称：{{ $store.state.account.username }}</div>
                    <div class="info">邮箱：{{ $store.state.account.email }}</div> 
                  </div>

              </div>

              <div class="card" style="margin-top: 20px;">
                <div class="card-header">
                  <span style="font-size: 130%;">我的帖子</span> <!--给文本加上样式需要用span括起来-->
                  <button type="button" class="btn btn-primary float-end" @click="click_post_blog_btn">
                      发帖
                  </button>
                </div>

                <div class="card-body">
                  <div data-bs-spy="scroll" data-bs-target="#navbar-example2" data-bs-root-margin="0px 0px -40%" data-bs-smooth-scroll="true" class="scrollspy-example bg-body-tertiary p-3 rounded-2" tabindex="0">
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
                                    <button type="button" class="btn btn-primary btn-sm" style="margin-right: 10px;" @click="getBlogInfo(blog)">查看</button>
                                    <button type="button" class="btn btn-secondary btn-sm" style="margin-right: 10px;" data-bs-toggle="modal" :data-bs-target="'#update-blog-' + blog.id">修改</button>
                                    <button type="button" class="btn btn-danger btn-sm" data-bs-toggle="modal" :data-bs-target="'#remove-blog-' + blog.id">删除</button> <!---->
                                    
                                    
                                    <!--以下是 修改 的弹窗-->
                                    <div class="modal fade" :id="'update-blog-' + blog.id" tabindex="-1">
                                      <div class="modal-dialog modal-xl">
                                        <div class="modal-content">
                                          <div class="modal-header">
                                              <h1 class="modal-title fs-5">编辑帖子</h1>
                                              <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                          </div>
                                          <div class="modal-body">
                                            <div class="mb-3">
                                                <label for="update-blog-title" class="form-label">标题</label>
                                                <input v-model="blog.title" type="text" class="form-control" :id="'update-blog-title' + blog.id" placeholder="请输入标题"> <!--v-model用来把表格输入的内容绑定到对象上-->
                                            </div>
                                            <div class="mb-3">
                                                <label for="update-blog-content" class="form-label">正文</label>
                                                <textarea v-model="blog.content" class="form-control" :id="'update-blog-content' + blog.id" rows="10" placeholder="请输入正文"></textarea>
                                            </div>
                                            <div class="mb-3">
                                              <label for="tag" class="form-label">标签</label>
                                              <select v-model="blog.tag" class="form-select form-sm">
                                                <!-- <option disabled selected>请选择标签</option> -->
                                                <option v-for="tag of tags" :key="tag.id" :value="tag.id" :selected="blog.tag==tag.id">{{ tag.title }}</option>
                                              </select>
                                            </div>
                                          </div>
                                          
                                          <div class="modal-footer">
                                              <div class="error-message">{{ blog.error_message }}</div>
                                              <button type="button" class="btn btn-primary" @click="updateBlog(blog)">确认修改</button> <!--@click=函数名 表示点击该按钮会触发该函数-->
                                              <button type="button" class="btn btn-secondary" data-bs-dismiss="modal" @click="getBloglist">取消</button>
                                          </div>
                                        </div>
                                      </div>
                                    </div>

                                    <!--以下是 删除 的弹窗-->
                                    <div class="modal fade" :id = "'remove-blog-' + blog.id" tabindex="-1">
                                      <div class="modal-dialog">
                                        <div class="modal-content">
                                          <div class="modal-header">
                                            <h5 class="modal-title fs-5">警告</h5>
                                            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                          </div>
                                          <div class="modal-body">
                                            <p>确认要删除该标签吗？</p>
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
  </div>
</template>
  
<script>

  import { useStore } from 'vuex'
  import { ref, reactive } from 'vue'
  import $ from 'jquery'
  import { Modal } from 'bootstrap/dist/js/bootstrap' // 用于输入完成后自动关闭悬浮窗
  import router from '../../router/index'


  export default {
    components: {
      
    },
    setup() {

      const store = useStore();
      let info = reactive({
        username: "",
        password: "",
        confirmPassword: "",
        photo: "",
        email: "",
      });

      const tags = ref([]);
      const blogs = ref([]);
      const followers = ref([]);
      const fans = ref([]);

      let numFollow = ref("");
      let numFan = ref("");
      let numBlog = ref("");

      const getInfo = () => {
        store.dispatch("getInfo", {
          success(resp) {
            info.username = resp.username;
            info.photo =  resp.photo;
            info.email = resp.email;
          },
          error() {
          }
        })
      };
      getInfo(); //每次进入页面，都需要更新account里面的全局变量

      const updateInfo = (info) => {
        $.ajax({
          url: "http://127.0.0.1:3000/account/update/",
          type: "post",
          headers: {
            Authorization: "Bearer " + store.state.account.token,
          },
          data: {
            newUsername: info.username,
            newPhoto: info.photo,
            newEmail: info.email,
          },
          success(resp) {
            if (resp.error_message === "success") {
              Modal.getInstance('#update-info').hide(); //关闭悬浮窗
              getInfo();
            } else {
              info.error_message = resp.error_message;
            }
          }
        })
      };

      const updatePassword = (info) => {
        $.ajax({
          url: "http://127.0.0.1:3000/account/updatepassword/",
          type: "post",
          headers: {
            Authorization: "Bearer " + store.state.account.token,
          },
          data: {
            newPassword: info.password,
            confirmPassword: info.confirmPassword,
          },
          success(resp) {
            if (resp.error_message === "success") {
              Modal.getInstance('#update-password').hide(); //关闭悬浮窗
              getInfo();
            } else {
              info.error_message = resp.error_message;
            }
          }
        })
      };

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
            author_id: store.state.account.id,
          },
          success(resp) {
            numBlog.value = JSON.parse(resp).numBlog;
            blogs.value = JSON.parse(resp).blogs;
          },
        })
      };
      getBloglist();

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

      const updateBlog = (blog) => {
          $.ajax({
              url: 'http://localhost:3000/blog/update/',
              type: 'post',
              headers: {
                  Authorization: "Bearer " + store.state.account.token,
              },
              data: {
                  blog_id: blog.id,
                  title: blog.title,
                  content: blog.content,
                  tag: blog.tag,
              },
              success(resp) {
                  if (resp.error_message === "success") {
                      Modal.getInstance('#update-blog-' + blog.id).hide(); //关闭悬浮窗
                      getBloglist();
                  } else {
                      blog.error_message = resp.error_message;
                  }
              }
          })
      };

      const click_post_blog_btn = () => {
        router.push({name: 'post'});
      };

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
                            likes: resp.likes,
                            dislikes: resp.dislikes,
                        }));
                        router.push({name: 'read'});
                    }
                },
                error() {
                  
                },
            })
      }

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
                    router.push({name: 'userinfo'});
                }
            },
            error() {
              
            },
        })
      }

      const followersList = () => {
        $.ajax({
          url: 'http://127.0.0.1:3000/friendship/followers/',
          type: 'get',
          headers: {
                  Authorization: "Bearer " + store.state.account.token,
          },
          data: {
              user_id: store.state.account.id,
          },
          success(resp) {
            followers.value = JSON.parse(resp).followers;
            numFollow.value = JSON.parse(resp).numFollow;
          }
        })
      };
      followersList(); //一进来个人空间，马上要执行一边获取列表

      const fansList = () => {
        $.ajax({
          url: 'http://127.0.0.1:3000/friendship/fans/',
          type: 'get',
          headers: {
                  Authorization: "Bearer " + store.state.account.token,
          },
          data: {
              follow_id: store.state.account.id,
          },
          success(resp) {
            fans.value = JSON.parse(resp).fans;
            numFan.value = JSON.parse(resp).numFan;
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
          error() {
          }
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
      }

      // const check_follow = (user) => {
      //   var flag = false;
        
      //   $.ajax({
      //     url: 'http://127.0.0.1:3000/friendship/followers/',
      //     type: 'get',
      //     headers: {
      //             Authorization: "Bearer " + store.state.account.token,
      //     },
      //     async: false, //ajax默认是异步操作（其后代码会立即执行，而不会等其回复），所以要改成同步，强行等到结果后再后续操作
      //     data: {
      //         user_id: store.state.account.id,
      //     },
      //     success(resp) {
      //       let myfollow = Object.values(JSON.parse(resp).followers).map(item => item.id);
      //       if (myfollow.includes(user.id)) {
      //         flag = true;
      //       }
      //     }
      //   })
      //   if (flag) {
      //     return true;
      //   }
      //   return false;
      // };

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
            // let myfollow = Object.values(JSON.parse(resp).followers).map(item => item.id);
            // if (myfollow.includes(user.id)) {
            //   flag = true;
            // }
          }
        })
        if (flag === 'true') {
          return true;
        }
        return false;
      };

      return {
        info,

        tags,
        blogs,
        followers,
        fans,
        numFollow,
        numFan,
        numBlog,

        getTaglist,

        getInfo,
        updateInfo,
        updatePassword,
        
        getBloglist,
        getBlogInfo,
        removeBlog,
        updateBlog,
        click_post_blog_btn,
        
        getUserInfo,

        followersList,
        fansList,
        addFollow,
        unFollow,
        check_follow,
      }
    }
  }
</script>

<style scoped>
 div.user-photo > img {
    border-radius: 50%;
  }
div.error-message {
    color: red;
}
</style>