<template>
  <div class="blog-list">
      <div class="card" style="margin-top: 20px;">
        <div class="card-header">
          <span style="font-size: 130%;">我的帖子</span> <!--给文本加上样式需要用span括起来-->
          <button type="button" class="btn btn-primary float-end" @click="click_post_blog_btn">
              发帖
          </button>
        </div>

        <div class="card-body">
            <table class="table table-striped table-hover">
                <thead> <!--表格的表头-->
                    <tr>
                        <th>标题</th>
                        <th>作者</th>
                        <th>发帖时间</th>
                        <th>修改时间</th>
                        <th>操作</th>
                    </tr>
                </thead>
                <tbody> <!--表格的内容体-->
                    <tr v-for="blog of blogs" :key="blog.id">
                        <td>{{ blog.title }}</td>
                        <td>{{ blog.authorId }}</td>
                        <td>{{ blog.createTime }}</td>
                        <td>{{ blog.updateTime }}</td>
                        <td>
                            <button type="button" class="btn btn-primary" style="margin-right: 10px;" @click="getBlogInfo(blog)">查看</button>
                            <button type="button" class="btn btn-secondary" style="margin-right: 10px;" data-bs-toggle="modal" :data-bs-target="'#update-blog-' + blog.id">修改</button>
                            <button type="button" class="btn btn-danger" data-bs-toggle="modal" :data-bs-target="'#remove-blog-' + blog.id">删除</button> <!---->
                            
                            
                            <!--以下是 修改 的弹窗-->
                            <div class="modal fade" :id="'update-blog-' + blog.id" tabindex="-1">
                              <div class="modal-dialog">
                                <div class="modal-content">
                                  <div class="modal-header">
                                      <h1 class="modal-title fs-5">编辑帖子</h1>
                                      <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                  </div>
                                  <div class="modal-body">
                                    <div class="mb-3">
                                        <label for="update-blog-title" class="form-label">标题</label>
                                        <input v-model="blog.title" type="text" class="form-control" id="update-blog-title" placeholder="请输入标题"> <!--v-model用来把表格输入的内容绑定到对象上-->
                                    </div>
                                    <div class="mb-3">
                                        <label for="update-blog-content" class="form-label">正文</label>
                                        <textarea v-model="blog.content" class="form-control" id="update-blog-content" rows="10" placeholder="请输入正文"></textarea>
                                    </div>
                                  </div>
                                  <div class="mb-3">
                                      <label for="tag" class="form-label">标签</label>
                                      <select v-model="blog.tag" class="form-select">
                                        <!-- <option disabled selected>请选择标签</option> -->
                                        <option v-for="tag of tags" :key="tag.id" :value="tag.id" :selected="blog.tag==tag.id">{{ tag.title }}</option>
                                      </select>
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
</template>

<script>

import { Modal } from 'bootstrap/dist/js/bootstrap'
import { useStore } from 'vuex'
import $ from 'jquery'
import { ref } from 'vue'
import router from '../../router/index'

export default {
  components: {
    
  },

  setup() {
    const store = useStore();
    const tags = ref([]);
    const blogs = ref([]);
    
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
          blogs.value = resp;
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
        url: 'http://127.0.0.1:3000/blog/info/',
        type: 'get',
        headers: {
          Authorization: "Bearer " + store.state.account.token,
        },
        data: {
          blog_id: blog.id,
        },
        success(resp) {
          if (resp.error_message === "success") {
            store.commit("updateBlog", {
              id: blog.id,
              author_name: resp.author_name,
              title: resp.title,
              tag_name: resp.tag_name,
              content: resp.content,
              create_time: resp.create_time,
              update_time: resp.update_time,
            });
            router.push({name: 'read'});
          }
        },
      })
    };

    return {
      tags,
      blogs,
      getBloglist,
      removeBlog,
      updateBlog,
      click_post_blog_btn,
      getBlogInfo,
    }
  }


}
</script>

<style scoped>
div.error-message {
    color: red;
}
</style>