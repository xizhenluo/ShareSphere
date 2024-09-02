<template>
  <div class="container">
      <div class="row">
          <div class="col-3">
              <div class="card" style="margin-top: 20px;">
                  <div class="card-body">
                      <img :src="$store.state.account.photo" alt="" style="width: 100%;">
                      <div class="info">粉丝数：</div>
                      <div class="info">获赞数：</div>
                      <div class="info">发帖数：</div>

                  </div>
              </div>
          </div>

          <div class="col-9">
            <div class="card" style="margin-top: 20px;">
                  <div class="card-header">
                    <span style="font-size: 130%;">个人信息</span>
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
          </div>
      </div>
  </div>
</template>
  
<script>

  import { useStore } from 'vuex'
  import { reactive } from 'vue'
  import $ from 'jquery'
  import { Modal } from 'bootstrap/dist/js/bootstrap' // 用于输入完成后自动关闭悬浮窗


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

      const getInfo = () => {
        store.dispatch("getInfo", {
          success(resp) {
            info.username = resp.username;
            info.photo =  resp.photo;
            info.email = resp.email;
            console.log(info);
          },
          error() {
          }
        })
      };
      getInfo();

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
      }

      return {
        info,
        getInfo,
        updateInfo,
        updatePassword,
      }
    }
  }
</script>

<style scoped>
div.error-message {
    color: red;
}
</style>