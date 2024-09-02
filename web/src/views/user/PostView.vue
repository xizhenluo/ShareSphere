<template>
  <ContentField>
    <div class="row justify-content-md-center">
        <div class="col-9">
            <form @submit.prevent="postBlog"> <!--prevent阻止默认行为-->
                <div class="mb-3">
                    <label for="title" class="form-label">标题</label>
                    <input v-model="title" type="text" class="form-control" id="title" placeholder="请输入标题"> <!--v-model可以把input里面的与setup()里面的参数联系起来-->
                </div>
                <div class="mb-3">
                    <label for="content" class="form-label">正文</label>
                    <textarea v-model="content" type="text" class="form-control" id="content" rows="10" placeholder="请输入正文"></textarea>
                </div>
                <div class="mb-3">
                    <label for="tag" class="form-label">标签</label>
                    <select class="form-select" v-model="tagid">
                      <option disabled selected>请选择标签</option>
                      <option v-for="tag of tags" :key="tag.id" :value="tag.id">{{ tag.title }}</option>
                    </select>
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
          let tagid = ref('');
          let title = ref('');
          let content = ref('');
          let error_message = ref('');
          const tags = ref([]);
          
          const store = useStore();
          const postBlog = () => {
              $.ajax({
                  url: "http://127.0.0.1:3000/blog/post/",
                  type: 'post',
                  headers: {
                      Authorization: "Bearer " + store.state.account.token,
                  },
                  data: {
                      tag: tagid.value, //以后要实现多选，JSON.stringify(),
                      title: title.value,
                      content: content.value,
                  },
                  success(resp) {
                      if (resp.error_message === "success") {
                          router.push({name: 'bloglist'});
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


          const click_exit_btn = () => {
            router.push({name: 'bloglist'});
          };

          return {
              tags,
              tagid,
              title,
              content,
              postBlog,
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