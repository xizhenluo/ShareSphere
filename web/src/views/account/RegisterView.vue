<template>
  <ContentField>
      <div class="row justify-content-md-center">
          <div class="col-3">
              <form @submit.prevent="register"> <!--prevent阻止默认行为-->
                  <div class="mb-3">
                      <label for="username" class="form-label">用户名</label>
                      <input v-model="username" type="text" class="form-control" id="username" placeholder="请输入用户名"> <!--v-model可以把input里面的与setup()里面的参数联系起来-->
                  </div>
                  <div class="mb-3">
                      <label for="password" class="form-label">密码</label>
                      <input v-model="password" type="password" class="form-control" id="password" placeholder="请输入密码">
                  </div>
                  <div class="mb-3">
                      <label for="confirmPassword" class="form-label">确认密码</label>
                      <input v-model="confirmPassword" type="password" class="form-control" id="confirmPassword" placeholder="请再次输入密码">
                  </div>
                  <div class="mb-3">
                      <label for="email" class="form-label">电子邮箱</label>
                      <input v-model="email" type="email" class="form-control" id="email" placeholder="请输入有效电子邮箱">
                  </div>
                  <div class="error-message">{{error_message}}</div>
                  <button type="submit" class="btn btn-primary">提交</button>
              </form>
          </div>
      </div>
  </ContentField>
</template>
  
<script>
  
  import ContentField from '../../components/ContentField.vue'
  import { ref } from 'vue'
  import router from '../../router/index'
  import $ from 'jquery'
  
  export default {
    components: {
      ContentField,
    },
    setup() {
        let username = ref('')
        let password = ref('')
        let confirmPassword = ref('')
        let email = ref('')
        let error_message = ref('')

        const register = () => { // register不会修改state的值，因此不要放在user.js文件中
            $.ajax ({
              url: "http://127.0.0.1:3000/account/register/",
              type: "post",
              data: {
                username: username.value,
                password: password.value,
                confirmPassword: confirmPassword.value,
                email: email.value,
              },
              success(resp) { // 实际上success()是success: function()的简写，表示关键字success对应的值是一个函数
                if (resp.error_message === "success") {
                    router.push({name: "login"})
                } else {
                  error_message.value = resp.error_message
                }
              },
              error(resp) {
                error_message.value = resp.error_message
              }
            })
        }

        return {
            username,
            password,
            confirmPassword,
            email,
            error_message,
            register,
        }
    }
  }
</script>

<style scoped>
  div.error-message {
    color: red;
  }
  button {
    width: 100%;
  }
</style>