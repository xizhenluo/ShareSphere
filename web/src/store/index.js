import { createStore } from 'vuex'
import ModuleAccount from './account'
import ModuleNoticeboard from './noticeboard'
import ModuleBlog from './blog'

export default createStore({
  state: {
  },
  getters: {
  },
  mutations: {
  },
  actions: {
  },
  modules: {
    account: ModuleAccount,
    noticeboard: ModuleNoticeboard,
    blog: ModuleBlog,
  }
})
