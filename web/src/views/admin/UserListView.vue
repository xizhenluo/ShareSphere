<template>
  <div class="user-list">
      <div class="card" style="margin-top: 20px;">
        <div class="card-header">
          <span style="font-size: 130%;">用户列表</span> <!--给文本加上样式需要用span括起来-->
        </div>

        <div class="card-body">
            <table class="table table-striped table-hover">
                <thead> <!--表格的表头-->
                    <tr>
                        <th>用户id</th>
                        <th>身份</th>
                        <th>头像</th>
                        <th>用户名</th>
                        <th>操作</th>
                    </tr>
                </thead>
                <tbody> <!--表格的内容体-->
                    <tr v-for="user of users" :key="user.id">
                        <td>{{ user.id }}</td>
                        <td v-if="user.isAdmin === true">管理员</td>
                        <td v-else-if="user.isAdmin === false">用户</td>
                        <td v-else></td>
                        <td>
                          <div class="user-photo">
                            <img :src="user.photo" alt="" style="width: 25px;">
                          </div>
                        </td>
                        <td>{{ user.username }}</td>
                        <td>
                            <button type="button" class="btn btn-secondary btn-sm" style="margin-right: 10px;" data-bs-toggle="modal" :data-bs-target="'#getinfo-' + user.id">查看</button>
                            <button type="button" class="btn btn-success btn-sm" style="margin-right: 10px;" data-bs-toggle="modal" :data-bs-target="'#admin-' + user.id" v-if="user.isAdmin === false">授权</button>
                            <button type="button" class="btn btn-warning btn-sm" style="margin-right: 10px;" data-bs-toggle="modal" :data-bs-target="'#admin-' + user.id" v-else-if="user.isAdmin === true">免权</button>
                            <button type="button" class="btn btn-danger btn-sm" data-bs-toggle="modal" :data-bs-target="'#remove-user-' + user.id">删除</button> <!---->
                            
                            <!--以下是 查看 的弹窗-->
                            <div class="modal fade" :id="'getinfo-' + user.id" tabindex="-1">
                              <div class="modal-dialog modal-xl">
                                <div class="modal-content">
                                  <div class="modal-header">
                                      <h1 class="modal-title fs-5">查看用户信息</h1>
                                      <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                  </div>
                                  <div class="modal-body">
                                    <div class="row">
                                      <div class="col-3">
                                        <img :src="user.photo" alt="" style="width: 100%;">
                                      </div>
                                      <div class="col-9">
                                        <div class="mb-3">
                                          <p>昵称： {{ user.username }}</p>
                                        </div>
                                        <div class="mb-3">
                                            <p>邮箱： {{ user.email }}</p>
                                        </div>
                                      </div>
                                    </div>
                                  </div>
                                  <div class="modal-footer">
                                      <button type="button" class="btn btn-secondary" data-bs-dismiss="modal" @click="getUserlist">关闭</button> <!--取消按钮绑定刷新函数，否则即使取消，前端也会留下修改草稿-->
                                  </div>
                                </div>
                              </div>
                            </div>

                            <!--以下是 授权/免权 的弹窗-->
                            <div class="modal fade" :id = "'admin-' + user.id" tabindex="-1">
                              <div class="modal-dialog">
                                <div class="modal-content">
                                  <div class="modal-header">
                                    <h5 class="modal-title fs-5">警告</h5>
                                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                  </div>
                                  <div class="modal-body">
                                    <p v-if="user.isAdmin === false">确认要授予该用户管理员权限吗？</p>
                                    <p v-else-if="user.isAdmin === true">确认要免除该用户的管理员权限吗？</p>
                                  </div>
                                  <div class="modal-footer">
                                    <div class="error-message">{{ user.error_message }}</div>
                                    <button type="button" class="btn btn-primary" @click="adminifyUser(user)" v-if="user.isAdmin === false">确定授予</button>
                                    <button type="button" class="btn btn-primary" @click="deadminifyUser(user)" v-else-if="user.isAdmin === true">确定免除</button>
                                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal" @click="getUserlist">算了</button>
                                  </div>
                                </div>
                              </div>
                            </div>

                            <!--以下是 删除 的弹窗-->
                            <div class="modal fade" :id = "'remove-user-' + user.id" tabindex="-1">
                              <div class="modal-dialog">
                                <div class="modal-content">
                                  <div class="modal-header">
                                    <h5 class="modal-title fs-5">警告</h5>
                                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                  </div>
                                  <div class="modal-body">
                                    <p>确认要删除该用户吗？</p>
                                  </div>
                                  <div class="modal-footer">
                                    <div class="error-message">{{ user.error_message }}</div>
                                    <button type="button" class="btn btn-primary" @click="removeUser(user)">确定删除</button>
                                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal" @click="getUserlist">手滑了</button>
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
</template>

<script>

import { Modal } from 'bootstrap/dist/js/bootstrap'
import { useStore } from 'vuex'
import $ from 'jquery'
import { ref } from 'vue'

export default {
  components: {
  },

  setup() {
    const store = useStore();
    const users = ref([]);

    const getUserlist = () => {
      $.ajax({
        url: "http://127.0.0.1:3000/userlist/get/",
        type: "get",
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        success(resp) {
          users.value = resp;
        },
      })
    };
    getUserlist();

    const removeUser = (user) => {
        $.ajax({
            url: 'http://127.0.0.1:3000/userlist/remove/',
            type: 'post',
            headers: {
                Authorization: "Bearer " + store.state.account.token,
            },
            data: {
                user_id: user.id,
            },
            success(resp) {
                if (resp.error_message === "success") {
                    Modal.getInstance('#remove-user-' + user.id).hide(); //关闭悬浮窗
                    getUserlist();
                } else {
                  user.error_message = resp.error_message;
                }
            }
        })
    };

    const adminifyUser = (user) => {
      $.ajax({
            url: 'http://127.0.0.1:3000/userlist/adminify/',
            type: 'post',
            headers: {
                Authorization: "Bearer " + store.state.account.token,
            },
            data: {
                user_id: user.id,
            },
            success(resp) {
                if (resp.error_message === "success") {
                    Modal.getInstance('#admin-' + user.id).hide(); //关闭悬浮窗
                    getUserlist();
                } else {
                  user.error_message = resp.error_message;
                }
            }
        })
    };

    const deadminifyUser = (user) => {
      $.ajax({
            url: 'http://127.0.0.1:3000/userlist/deadminify/',
            type: 'post',
            headers: {
                Authorization: "Bearer " + store.state.account.token,
            },
            data: {
                user_id: user.id,
            },
            success(resp) {
                if (resp.error_message === "success") {
                    Modal.getInstance('#admin-' + user.id).hide(); //关闭悬浮窗
                    getUserlist();
                } else {
                  user.error_message = resp.error_message;
                }
            }
        })
    }

    return {
      users,
      getUserlist,
      removeUser,
      adminifyUser,
      deadminifyUser,
    }
  }
}
</script>

<style scoped>
  div.user-list {
    width: 80vw; /* 60%的浏览器宽度 */ /* 注意这是在css中，所以必须带分号; */
    height: 70vh;
    margin: 30px auto; /* 距离上边距40px，auto左右居中 */
  }
  div.user-photo > img {
    border-radius: 50%;
  }
  div.error-message {
    color: red;
  }
</style>