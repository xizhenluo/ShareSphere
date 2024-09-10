import { createStore } from 'vuex'
import ModuleAccount from './account'
import ModuleChat from './chat'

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
    chat: ModuleChat,
  }
})
