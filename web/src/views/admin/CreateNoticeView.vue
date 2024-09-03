<template>
    <ContentField>
      <div class="row justify-content-md-center">
          <div class="col-9">
              <form @submit.prevent="postNotice"> <!--prevent阻止默认行为-->
                  <div class="mb-3">
                      <label for="title" class="form-label">标题</label>
                      <input v-model="title" type="text" class="form-control" id="title" placeholder="请输入公告的标题"> <!--v-model可以把input里面的与setup()里面的参数联系起来-->
                  </div>
                  <div class="mb-3">
                      <label for="content" class="form-label">正文</label>
                      <textarea v-model="content" type="text" class="form-control" id="content" rows="10" placeholder="请输入公告的内容"></textarea>
                  </div>
                  <div class="error-message">{{error_message}}</div>
                  <button type="submit" class="btn btn-primary">发布</button>
                  <button type="button" class="btn btn-secondary" style="margin-left: 10px;" @click="click_exit_btn">
                  返回
                  </button>
              </form>
          </div>
      </div>
  </ContentField>
</template>

<script>
    import ContentField from '../../components/ContentField.vue'
    import $ from 'jquery';
    import { useStore } from 'vuex';
    import { ref } from 'vue';
    import router from '../../router/index'

    export default {
        components: {
            ContentField,
        },

        setup() {
            let title = ref('');
            let content = ref('');
            let error_message = ref('');
            
            const store = useStore();
            const postNotice = () => {
                $.ajax({
                    url: "http://127.0.0.1:3000/noticeboard/post/",
                    type: 'post',
                    headers: {
                        Authorization: "Bearer " + store.state.account.token,
                    },
                    data: {
                        title: title.value,
                        content: content.value,
                    },
                    success(resp) {
                        if (resp.error_message === "success") {
                            router.push({name: 'noticeboard'});
                        } else {
                            error_message.value = resp.error_message;
                        }
                        console.log(resp);
                    },
                    error(resp) {
                        error_message.value = resp.error_message;
                        console.log(resp);
                    }    
                })
            };

            const click_exit_btn = () => {
                router.push({name: 'noticeboard'});
            };

            return {
                title,
                content,
                postNotice,
                click_exit_btn,
                error_message,
            }
        }
    }
</script>

<style scoped>
  div.error-message {
    color: red;
  }
</style>