<template>
  <div class="tag-list">
      <div class="card" style="margin-top: 20px;">
        <div class="card-header">
          <span style="font-size: 130%;">标签分类</span> <!--给文本加上样式需要用span括起来-->
          <button type="button" class="btn btn-primary float-end" v-if="$store.state.account.is_admin === 'true'" data-bs-toggle="modal" data-bs-target="#add-tag">
              新建标签
          </button>

          <!--以下是 新建 的弹窗-->
          <div class="modal fade" id="add-tag" tabindex="-1">
            <div class="modal-dialog">
              <div class="modal-content">
                <div class="modal-header">
                    <h1 class="modal-title fs-5">新建标签</h1>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body">
                  <div class="mb-3">
                    <label for="add-tag-title" class="form-label">标签名称</label>
                    <input v-model="tagadd.title" type="text" class="form-control" id="add-tag-title" placeholder="请输入标签名称"> <!--v-model用来把表格输入的内容绑定到对象上-->
                  </div>
                  <div class="mb-3">
                    <label for="add-tag-description" class="form-label">标签描述</label>
                    <textarea v-model="tagadd.description" class="form-control" id="add-tag-description" rows="3" placeholder="请输入标签描述"></textarea>
                  </div>
                </div>
                <div class="modal-footer">
                  <div class="error-message">{{ tagadd.error_message }}</div>
                  <button type="button" class="btn btn-primary" @click="addTag(tagadd)">确认新建</button> <!--@click=函数名 表示点击该按钮会触发该函数-->
                  <button type="button" class="btn btn-secondary" data-bs-dismiss="modal" @click="getTaglist">取消</button>
                </div>
              </div>
            </div>
          </div>

        </div>

        <div class="card-body">
            <table class="table table-striped table-hover">
                <thead> <!--表格的表头-->
                    <tr>
                        <th>标签索引</th>
                        <th>标签名</th>
                        <th>描述</th>
                        <th>操作</th>
                    </tr>
                </thead>
                <tbody> <!--表格的内容体-->
                    <tr v-for="tag of tags" :key="tag.id">
                        <td>{{ tag.id }}</td>
                        <td>{{ tag.title }}</td>
                        <td>{{ tag.description }}</td>
                        <td>
                            <button type="button" class="btn btn-primary btn-sm" style="margin-right: 10px;" data-bs-toggle="modal" :data-bs-target="'#update-tag-' + tag.id">修改</button>
                            <button type="button" class="btn btn-danger btn-sm" data-bs-toggle="modal" :data-bs-target="'#remove-tag-' + tag.id">删除</button> <!---->

                            
                            
                            <!--以下是 修改 的弹窗-->
                            <div class="modal fade" :id="'update-tag-' + tag.id" tabindex="-1">
                              <div class="modal-dialog">
                                <div class="modal-content">
                                  <div class="modal-header">
                                      <h1 class="modal-title fs-5">修改标签信息</h1>
                                      <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                  </div>
                                  <div class="modal-body">
                                    <div class="mb-3">
                                        <label for="update-tag-title" class="form-label">标签名称</label>
                                        <input v-model="tag.title" type="text" class="form-control" id="update-tag-title" placeholder="请输入标签名称"> <!--v-model用来把表格输入的内容绑定到对象上-->
                                    </div>
                                    <div class="mb-3">
                                        <label for="update-tag-description" class="form-label">标签描述</label>
                                        <textarea v-model="tag.description" class="form-control" id="update-tag-description" rows="3" placeholder="请输入标签描述"></textarea>
                                    </div>
                                  </div>
                                  <div class="modal-footer">
                                      <div class="error-message">{{ tag.error_message }}</div>
                                      <button type="button" class="btn btn-primary" @click="updateTag(tag)">确认修改</button> <!--@click=函数名 表示点击该按钮会触发该函数-->
                                      <button type="button" class="btn btn-secondary" data-bs-dismiss="modal" @click="getTaglist">取消</button>
                                  </div>
                                </div>
                              </div>
                            </div>

                            <!--以下是 删除 的弹窗-->
                            <div class="modal fade" :id = "'remove-tag-' + tag.id" tabindex="-1">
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
                                    <div class="error-message">{{ tag.error_message }}</div>
                                    <button type="button" class="btn btn-primary" @click="removeTag(tag)">确定删除</button>
                                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal" @click="getTaglist">手滑了</button>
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
import { ref, reactive } from 'vue'

export default {
  components: {
    
  },

  setup() {
    const store = useStore();
    const tags = ref([]);

    const tagadd = reactive({
        title: "",
        description: "",
        error_message: "",
    })

    const addTag = () => { //绑定一个事件（绑到点击创建按钮）
        tagadd.error_message = ""
        $.ajax({
            url: 'http://127.0.0.1:3000/tag/add/',
            type: 'post',
            headers: {
                Authorization: "Bearer " + store.state.account.token,
            },
            data: {
                title: tagadd.title, //注意不要加value，因为不是ref
                description: tagadd.description,
            },
            success(resp) {
                if (resp.error_message === "success") {
                    tagadd.title = "";
                    tagadd.description = "";
                    tagadd.content = "";
                    Modal.getInstance("#add-tag").hide(); //关闭悬浮窗
                    getTaglist();
                } else {
                    tagadd.error_message = resp.error_message;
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

    const removeTag = (tag) => {
        $.ajax({
            url: 'http://127.0.0.1:3000/tag/remove/',
            type: 'post',
            headers: {
                Authorization: "Bearer " + store.state.account.token,
            },
            data: {
                tag_id: tag.id,
            },
            success(resp) {
                if (resp.error_message === "success") {
                    Modal.getInstance('#remove-tag-' + tag.id).hide(); //关闭悬浮窗
                    getTaglist();
                } else {
                  tag.error_message = resp.error_message;
                }
            }
        })
    };

    const updateTag = (tag) => {
            $.ajax({
                url: 'http://localhost:3000/tag/update/',
                type: 'post',
                headers: {
                    Authorization: "Bearer " + store.state.account.token,
                },
                data: {
                    tag_id: tag.id,
                    title: tag.title,
                    description: tag.description,
                },
                success(resp) {
                    if (resp.error_message === "success") {
                        Modal.getInstance('#update-tag-' + tag.id).hide(); //关闭悬浮窗
                        getTaglist();
                    } else {
                        tag.error_message = resp.error_message;
                    }
                }
            })
        }

    return {
      tags,
      tagadd,
      addTag,
      getTaglist,
      removeTag,
      updateTag,
    }
  }


}
</script>

<style scoped>
div.tag-list {
  width: 80vw; /* 60%的浏览器宽度 */ /* 注意这是在css中，所以必须带分号; */
  height: 70vh;
  margin: 30px auto; /* 距离上边距40px，auto左右居中 */
}
div.error-message {
    color: red;
}
</style>