<template>
    <div class="collection-list">
        <div class="card" style="margin-top: 20px; height: 740px;">
            <div class="card-header">
                <span style="font-size: 130%;">
                    <font-awesome-icon icon="fa-solid fa-face-grin-stars" />
                    我的收藏列表
                </span> <!--给文本加上样式需要用span括起来-->
            </div>

            <div class="card-body">
                <table class="table table-sm table-striped table-hover">
                    <thead>
                        <th>
                            <font-awesome-icon icon="fa-solid fa-t" />
                            标题
                        </th>
                        <th>
                            <font-awesome-icon icon="fa-solid fa-hourglass-start" />
                            发帖时间
                        </th>
                        <th>
                            <font-awesome-icon icon="fa-solid fa-hourglass-end" />
                            修改时间
                        </th>
                    </thead>

                    <tbody style="overflow-y: auto;">
                        <tr v-for="blog of blogs" :key="blog.id">
                            <td @click="readBlog(blog)" style="cursor: pointer;">{{ blog.title }}</td>
                            <td @click="readBlog(blog)" style="cursor: pointer;">{{ blog.createTime }}</td>
                            <td @click="readBlog(blog)" style="cursor: pointer;">{{ blog.updateTime }}</td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</template>

<script>
import { useStore } from 'vuex';
import { ref } from 'vue'
import $ from 'jquery';
import router from '../../router/index'

export default {
    components: {

    },

    setup() {
        const store = useStore();
        const blogs = ref([]);

        let numCollect = ref("");

        const readBlog = (blog) => {
            $.ajax({
                url: "http://127.0.0.1:3000/blog/read/",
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
                            collects: resp.collects,
                            seens: resp.seens,
                        }));
                        router.push({ name: 'read' });
                    }
                },
                error() {

                },
            })
        }

        const getCollectList = () => {
            $.ajax({
                url: "http://127.0.0.1:3000/collect/list/",
                type: "get",
                headers: {
                    Authorization: "Bearer " + store.state.account.token,
                },
                data: {
                    //tag:tagid,
                    user_id: store.state.account.id,
                },
                success(resp) {
                    numCollect.value = JSON.parse(resp).numCollects;
                    blogs.value = JSON.parse(resp).collects;
                },
            })
        };
        getCollectList();

        return {
            numCollect,
            blogs,
            getCollectList,
            readBlog,
        }
    }
}
</script>

<style scoped>
div.collection-list {
    width: 50vw;
    /* 60%的浏览器宽度 */
    /* 注意这是在css中，所以必须带分号; */
    height: 70vh;
    margin: 30px auto;
    /* 距离上边距40px，auto左右居中 */
}
</style>