import $ from 'jquery'

// account模块的全局信息

export default {
    state: {
        id: "",
        username: "",
        photo: "",
        email: "",
        token: "",
        is_login: false,
        is_admin: false,
    },
    getters: {

    },
    mutations: {
        updateUser(state, user) { //更改用户一般信息
            state.id = user.id;
            state.username = user.username;
            state.photo = user.photo;
            state.email = user.email;
            state.is_login = user.is_login;
        },
        updateAdmin(state, is_admin) { //更改用户管理员身份
            state.is_admin = is_admin;
        },
        updateToken(state, token) {
            state.token = token;
        },
        logout(state) {
            state.id = "";
            state.username = "";
            state.photo = "";
            state.email = "";
            state.token = "";
            state.is_login = false;
            state.is_admin = false;
        },
    },
    actions: {
        login(context, data) {
            $.ajax({
                url: "http://127.0.0.1:3000/account/token/",
                type: "post",
                data: {
                    username: data.username,
                    password: data.password,
                },
                success(resp) {
                    if (resp.error_message === "success") {
                        localStorage.setItem("jwt_token", resp.token);
                        localStorage.setItem("is_admin", resp.is_admin);
                        context.commit("updateToken", resp.token);
                        context.commit("updateAdmin", resp.is_admin);
                        data.success(resp);
                    } else {
                        data.error(resp);
                    }
                },
                error(resp) {
                    data.error(resp);
                },
            })
        },
        getInfo(context, data) {
            $.ajax({
                url: "http://127.0.0.1:3000/account/info/",
                type: "get",
                headers: {
                    Authorization: "Bearer " + context.state.token,
                },
                success(resp) {
                    if (resp.error_message === "success") {
                        context.commit("updateUser", {
                            ...resp,
                            is_login: true,
                        })
                        data.success(resp);
                    } else {
                        data.error(resp);
                    }
                },
                error(resp) {
                    data.error(resp);
                },
            })
        },
        logout(context) {

            localStorage.removeItem("user_info");
            localStorage.removeItem("blog_info");
            localStorage.removeItem("notice_info");

            localStorage.removeItem("chatter_info");

            localStorage.removeItem("jwt_token");
            localStorage.removeItem("is_admin");

            localStorage.removeItem("keyword");

            context.commit("logout");
        },
    },
    modules: {

    }
}