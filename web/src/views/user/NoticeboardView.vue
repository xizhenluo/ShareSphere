<template>
  <div class="notice-list">
      <div class="card" style="margin-top: 20px;">
        <div class="card-header">
          <span style="font-size: 130%;">公告栏</span> <!--给文本加上样式需要用span括起来-->
          <button type="button" class="btn btn-primary float-end" @click="click_create_btn" v-if="$store.state.account.is_admin === 'true'">
              发布公告
          </button>
        </div>

        <div class="card-body">
            <table class="table table-striped table-hover">
                <thead> <!--表格的表头-->
                    <tr>
                        <th>发布者</th>
                        <th>标题</th>
                        <th>发布日期</th>
                        <th>操作</th>
                    </tr>
                </thead>
                <tbody> <!--表格的内容体-->
                    <tr v-for="note of notes" :key="note.id">
                        <td>{{ note.adminId }}</td>
                        <td>{{ note.title }}</td>
                        <td>{{ note.createTime }}</td>
                        <td>
                            <button type="button" class="btn btn-secondary" style="margin-right: 10px;" @click="getNoticeInfo(note)">查看</button>
                            <button type="button" class="btn btn-danger" data-bs-toggle="modal" :data-bs-target="'#remove-note-' + note.id" v-if="$store.state.account.is_admin === 'true'">删除</button> <!---->

                            <!--以下是 删除 的弹窗-->
                            <div class="modal fade" :id = "'remove-note-' + note.id" tabindex="-1">
                              <div class="modal-dialog">
                                <div class="modal-content">
                                  <div class="modal-header">
                                    <h5 class="modal-title fs-5">警告</h5>
                                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                  </div>
                                  <div class="modal-body">
                                    <p>确认要删除该公告吗？</p>
                                  </div>
                                  <div class="modal-footer">
                                    <button type="button" class="btn btn-primary" @click="removeNotice(note)">确定删除</button>
                                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal" @click="getlist">手滑了</button>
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
  import { ref } from 'vue';
  import { useStore } from 'vuex';
  import $ from 'jquery';
  import router from '@/router';

  export default {
    components: {

    },
    setup() {
      const notes = ref([]);
      const store = useStore();

      const getlist = () => {
        $.ajax({
          url: 'http://127.0.0.1:3000/noticeboard/getlist/',
          type: 'get',
          headers: {
            Authorization: "Bearer " + store.state.account.token,
          },
          success(resp) {
            notes.value = resp;
            console.log(resp);
          },
          error(resp) {
            console.log(resp);
          }
        })
      };
      getlist();

      const removeNotice = (note) => {
        $.ajax({
          url: 'http://127.0.0.1:3000/noticeboard/remove/',
          type: 'post',
          headers: {
              Authorization: "Bearer " + store.state.account.token,
          },
          data: {
              notice_id: note.id,
          },
          success(resp) {
              if (resp.error_message === "success") {
                  Modal.getInstance('#remove-note-' + note.id).hide(); //关闭悬浮窗
                  getlist();
                  console.log(resp);
              } else {
                console.log(resp);
              }
          }
        })
      };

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
              store.commit("updateNotice", {
                id: note.id,
                admin_name: resp.admin_name,
                title: resp.title,
                content: resp.content,
                createtime: resp.create_time,
              });
              console.log(resp);
              router.push({name: 'note'});
            } else {
              console.log(resp);
            }
          },
          error(resp) {
            console.log(resp);
          }
        })
      };

      const click_create_btn = () => {
        router.push({name: 'post-note'});
      }

      return {
        notes,
        getlist,
        removeNotice,
        getNoticeInfo,
        click_create_btn,
      }
    }
  }
</script>

<style scoped>
  div.notice-list {
    width: 80vw; /* 60%的浏览器宽度 */ /* 注意这是在css中，所以必须带分号; */
    height: 70vh;
    margin: 30px auto; /* 距离上边距40px，auto左右居中 */
  }
</style>