// import $ from 'jquery'

export default ({
    state: {
        status: '',
        socket: null,
        // sender_id: "",
        // receiver_id: "",
    },
    getters: {
    },
    mutations: {
        updateStatus(state, status) {
            state.status = status;
        },
        updateSocket(state, socket) {
            state.socket = socket;
        },
    },
    actions: {
    },
    modules: {
    }
  })