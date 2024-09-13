import { createRouter, createWebHistory } from 'vue-router'
import store from '../store/index'

import HomeView from '../views/HomeView.vue'

import LoginView from '../views/account/LoginView.vue'
import InfoView from '../views/account/InfoView.vue'
import RegisterView from '../views/account/RegisterView.vue'

import UserListView from '../views/admin/UserListView.vue'
import TagSettingView from '../views/admin/TagSettingView.vue'


import NewContentView from '../views/user/NewContentView.vue'
import NoticeboardView from '../views/user/NoticeboardView.vue'
import CreateNoticeView from '../views/admin/CreateNoticeView.vue'
import NoteView from '../views/user/NoteView.vue'
import PostView from '../views/user/PostView.vue'
import ReadingView from '../views/user/ReadingView.vue'
import UserInfoView from '@/views/user/UserInfoView.vue'
import ChatBoxView from '@/views/user/ChatBoxView.vue'
import MyCollectionView from '@/views/user/MyCollectionView.vue'
import SearchingView from '@/views/user/SearchingView.vue'

import NotFound from '../views/error/NotFound.vue'


const routes = [
  {// 首页
    path: '/',
    name: 'home',
    component: HomeView,
    meta: {
      requestAuth: false,
    },
  },
  {// 登录
    path: '/account/token/',
    name: 'login',
    component: LoginView,
    meta: {
      requestAuth: false,
    },
  },
  {// 注册
    path: '/account/register/',
    name: 'register',
    component: RegisterView,
    meta: {
      requestAuth: false,
    },
  },
    {// 搜索结果
      path: '/search/',
      name: 'search',
      component: SearchingView,
      meta: {
        requestAuth: true,
      },
    },
  {// 个人空间
    path: '/account/info/',
    name: 'info',
    component: InfoView,
    meta: {
      requestAuth: true,
    },
  },
  {// 其他用户空间
    path: '/user/info/',
    name: 'userinfo',
    component: UserInfoView,
    meta: {
      requestAuth: true,
    },
  },
  {// 聊天页面
    path: '/chatbox/',
    name: 'chatbox',
    component: ChatBoxView,
    meta: {
      requestAuth: true,
    },
  },
  {// 我的收藏
    path: '/account/collection/',
    name: 'collection',
    component: MyCollectionView,
    meta: {
      requestAuth: true,
    },
  },
  {// 动态
    path: '/user/newcontent/',
    name: 'new_content',
    component: NewContentView,
    meta: {
      requestAuth: true,
    },
  },
  {// 公告栏
    path: '/noticeboard/',
    name: 'noticeboard',
    component: NoticeboardView,
    meta: {
      requestAuth: true,
    },
  },
  {// 发布公告
    path: '/noticeboard/post/',
    name: 'post-note',
    component: CreateNoticeView,
    meta: {
      requestAuth: true,
    },
  },
  {// 公告详情
    path: '/noticeboard/note/',
    name: 'note',
    component: NoteView,
    meta: {
      requestAuth: true,
    },
  },
  {// 编辑发布帖子
    path: '/post/',
    name: 'post',
    component: PostView,
    meta: {
      requestAuth: true,
    },
  },
  {// 阅读帖子
    path: '/read/',
    name: 'read',
    component: ReadingView,
    meta: {
      requestAuth: true,
    },
  },
  {//用户列表
    path: '/admin/userlist/',
    name: 'userlist',
    component: UserListView,
    meta: {
      requestAuth: true,
    },
  },
  {// 标签管理
    path: '/admin/tag/',
    name: 'tag',
    component: TagSettingView,
    meta: {
      requestAuth: true,
    },
  },
  {// 404
    path: "/404/",
    name: "404",
    component: NotFound,
    meta: {
      requestAuth: false,
    },
  },
  {
    path: "/:catchAll(.*)", // 匹配顺序从上到下，所以前面都不匹配则重定向到404页面。（其中.*表示任意字符）
    redirect: "/404/",
  },
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => { // 在每次通过router进入某个页面之前会执行的函数
  // to表示需要跳转到的目标页面，from表示从哪个页面跳转，next表示执行的操作

  const jwt_token = localStorage.getItem("jwt_token") //每次路由之前先从localStorage里面取出jwt_token
  const is_admin = localStorage.getItem("is_admin");

  if (jwt_token) { // 如果jwt_token存在，则在内存中更新token
    store.commit("updateToken", jwt_token)
    store.commit("updateAdmin", is_admin)
    store.dispatch("getInfo", { // 验证token是否有效，是则跳转到目标页面，否则删除localStorage中的jwt_token并且跳转到登录页面
      success() {
        next();
      },
      error() {
        localStorage.removeItem('jwt_token')
        localStorage.removeItem('is_admin')
        next({ name: "login" })
      }
    })
  } else { // 如果jwt_token不存在，则判断目标页面是否需要授权
    if (to.meta.requestAuth && !store.state.account.is_login) { //如果目标页面需要授权而未登录，则跳转到登录页面
      next({ name: "login" })
    } else { //否则，直接跳转到目标页面
      next()
    }
  }
})

export default router
