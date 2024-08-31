

export default {
    state: {
        id: "",
        admin_name: "",
        title: "",
        content: "",
        createtime: "",
    },

    getters: {

    },

    mutations: {
        updateNotice(state, note) {
            state.id = note.id;
            state.admin_name = note.admin_name;
            state.title = note.title;
            state.content = note.content;
            state.createtime = note.createtime;
        },
        logout(state) {
            state.id = "";
            state.admin_name = "";
            state.title = "";
            state.content = "";
            state.createtime = "";
        }
    },

    actions: {
        logout(context) {
            context.commit("logout");
        },
    },

    modules: {

    }
}