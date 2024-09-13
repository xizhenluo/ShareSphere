<template>
  <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container"> <!-- 如果用container-fluid就会比较宽 -->
      <!-- <a class="navbar-brand" href="/">ShareSphere</a> --> <!-- 商标 --> <!-- 通过修改超链接href的值可以实现点击跳转 -->
      <!-- 上述使用<a></a>的方法会导致每次切换页面时重新刷新，可以换成如下用<router-link></router-link> -->
      <router-link class="navbar-brand" :to="{ name: 'home' }">ShareSphere</router-link> <!-- 跳转页面可以用定义的name来引导 -->
      <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarText"
        aria-controls="navbarText" aria-expanded="false" aria-label="Toggle navigation">
        <span class="navbar-toggler-icon"></span>
      </button>
      <div class="collapse navbar-collapse" id="navbarText">
        <ul class="navbar-nav me-auto mb-2 mb-lg-0">
          <li class="nav-item">
            <router-link :class="route_name == 'home' ? 'nav-link active' : 'nav-link'" :to="{ name: 'home' }">
              <font-awesome-icon icon="fa-solid fa-house" style="color: #ffffff;" />
              首页
            </router-link>
          </li>
          <li class="nav-item">
            <router-link :class="route_name == 'new_content' ? 'nav-link active' : 'nav-link'"
              :to="{ name: 'new_content' }">
              <font-awesome-icon :icon="['fas', 'compass']" style="color: #ffffff;" />
              动态
            </router-link>
          </li>
          <li class="nav-item">
            <router-link :class="route_name == 'noticeboard' ? 'nav-link active' : 'nav-link'"
              :to="{ name: 'noticeboard' }">
              <font-awesome-icon icon="fa-solid fa-bell" style="color: #ffffff;" />
              公告
            </router-link>
          </li>
          <form class="d-flex" role="search" @submit.prevent="search">
            <input v-model="keyword" class="form-control me-2" type="search" placeholder="Search" aria-label="Search">
            <button class="btn btn-outline-success text-nowrap" type="submit">
              <font-awesome-icon icon="fa-solid fa-magnifying-glass" />
              搜索
            </button>
          </form>
          <!-- 上述注意事项：如果要使用表达式，就需要加上:，上述三目运算使得class能够根据情况选择不同的值 -->
        </ul>

        <!-- 导航栏右半部分，是下滑菜单 -->
        <ul class="navbar-nav" v-if="$store.state.account.is_login"> <!--$表示取值-->
          <li class="nav-item dropdown">
            <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">
              {{ $store.state.account.username }}
            </a>
            <ul class="dropdown-menu">
              <li><router-link class="dropdown-item" :to="{ name: 'info' }">
                  <font-awesome-icon icon="fa-solid fa-cube" />
                  我的空间
                </router-link></li>
              <li><router-link class="dropdown-item" :to="{ name: 'collection' }">
                  <font-awesome-icon icon="fa-solid fa-heart" />
                  我的收藏
                </router-link></li>
              <li><router-link class="dropdown-item" :to="{ name: 'chatbox' }">
                  <font-awesome-icon icon="fa-solid fa-comments" />
                  聊天室
                </router-link></li>
              <li>
                <hr class="dropdown-divider">
              </li>
              <li v-if="$store.state.account.is_admin === 'true'"><router-link class="dropdown-item"
                  :to="{ name: 'userlist' }">
                  <font-awesome-icon icon="fa-solid fa-users-gear" />
                  用户管理
                </router-link></li>
              <li v-if="$store.state.account.is_admin === 'true'"><router-link class="dropdown-item"
                  :to="{ name: 'tag' }">
                  <font-awesome-icon icon="fa-solid fa-tags" />
                  标签管理
                </router-link></li>
              <li>
                <hr class="dropdown-divider">
              </li>
              <li>
                <router-link class="dropdown-item" @click="logout" :to="{ name: 'login' }">
                  <font-awesome-icon icon="fa-solid fa-right-to-bracket" />
                  退出
                </router-link>
              </li>
            </ul>
          </li>
        </ul>

        <ul class="navbar-nav" v-else>
          <li class="nav-item dropdown">
            <router-link class="nav-link" :to="{ name: 'login' }" role="button">
              <font-awesome-icon icon="fa-solid fa-fingerprint" />
              登录
            </router-link>
          </li>
          <li class="nav-item dropdown">
            <router-link class="nav-link" :to="{ name: 'register' }" role="button">
              <font-awesome-icon icon="fa-solid fa-user-plus" />
              注册
            </router-link>
          </li>
        </ul>

      </div>
    </div>
  </nav>
</template>

<script>

import { useRoute } from 'vue-router'; // 引入获取当前页面路径所需的组件
import { computed, ref } from 'vue'; // 引入对变量做实时计算所需的组件
import { useStore } from 'vuex';
import router from '../router/index'

export default {
  setup() {
    const store = useStore();
    const route = useRoute() // 取出当前所在的页面路径
    let route_name = computed(() => route.name) // 计算route的name，赋值给变量route_name

    const keyword = ref('');
    keyword.value = localStorage.getItem("keyword");
    // const alls = ref([]);


    const logout = () => {
      store.dispatch("logout")
    }

    const search = () => {
      if (keyword.value !== '') {
        localStorage.setItem("keyword", keyword.value);
        if (route.name != 'search') {
          router.push({ name: 'search' });
        } else {
          router.go(0);
        }
      }
    }

    return {
      route_name,
      keyword,
      logout,
      search,
    }
  }
}

</script>

<style scoped></style>