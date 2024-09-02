
export default {
    state: {
        id: "",
        author_name: "",
        title: "",
        content: "",
        tag_name: "",
        create_time: "",
        update_time: "",
    },

    getters: {

    },

    mutations: {
        updateBlog(state, blog) {
            state.id = blog.id;
            state.author_name = blog.author_name;
            state.title = blog.title;
            state.tag_name = blog.tag_name;
            state.content = blog.content;
            state.create_time = blog.create_time;
            state.update_time = blog.update_time;
        },
        logout(state) {
            state.id = "";
            state.author_name = "";
            state.title = "";
            state.content = "";
            state.tag_name = "";
            state.create_time = "";
            state.update_time = "";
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