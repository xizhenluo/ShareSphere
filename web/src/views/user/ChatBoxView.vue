<template>

    <div class="toast-container position-fixed bottom-0 end-0 p-3">
        <div ref="toastElement" class="toast align-items-center" role="alert" aria-live="assertive" aria-atomic="true"
            style="background-color: #FFD1E4;">
            <div class="d-flex">
                <div class="toast-body">
                    <span>{{ reminderContent }}</span>
                </div>
                <button type="button" class="btn-close me-2 m-auto" data-bs-dismiss="toast" aria-label="Close"></button>
            </div>
        </div>
    </div>


    <div class="card" style="width: 960px; height: 756px; margin: 45px auto;">
        <div class="card-body">
            <div class="row" style="width: 100%; height: 720px;">
                <div class="col-4">
                    <div class="card" style="height: 720px; width: 100%; border: none; background-color: #E9E7E6;">
                        <div class="card-body border-dark border-end boarder-4">
                            <ul class="nav justify-content-center" role="tablist"
                                style="width: 100%; background-color: black;">
                                <li class="nav-item">
                                    <a href="#msglist" class="nav-link" data-bs-toggle="tab"
                                        :class="{ active: activeTab === 0 }" @click="setActiveTab(0)">
                                        <font-awesome-icon
                                            :icon="activeTab === 0 ? ['fas', 'comment'] : ['far', 'comment']"
                                            :style="activeTab === 0 ? { color: '#95ec69' } : { color: '#ffffff' }" />
                                        <span
                                            v-if="unreadSenders != undefined && unreadSenders != null && unreadSenders.length > 0"
                                            class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
                                            {{ numUnreadMessage > 99 ? "99+" : numUnreadMessage }}
                                        </span>
                                    </a>

                                </li>

                                <li class="nav-item">
                                    <a href="#follows" class="nav-link" data-bs-toggle="tab"
                                        :class="{ active: activeTab === 1 }" @click="setActiveTab(1)">
                                        <font-awesome-icon :icon="activeTab === 1 ? ['fas', 'eye'] : ['far', 'eye']"
                                            :style="activeTab === 1 ? { color: '#95ec69' } : { color: '#ffffff' }" />
                                    </a>
                                </li>

                                <li class="nav-item">
                                    <a href="#fans" class="nav-link" data-bs-toggle="tab"
                                        :class="{ active: activeTab === 2 }" @click="setActiveTab(2)">
                                        <font-awesome-icon :icon="activeTab === 2 ? ['fas', 'smile'] : ['far', 'smile']"
                                            :style="activeTab === 2 ? { color: '#95ec69' } : { color: '#ffffff' }" />
                                    </a>
                                </li>
                            </ul>
                            <div class="tab-content">

                                <!--未读消息列表-->
                                <div class="container tab-pane fade" id="msglist"
                                    style="margin-top: 10px; overflow-y: auto;">
                                    <table class="table table-sm table-hover table-borderless table-active-bg">
                                        <tbody>
                                            <tr v-for="unreadSender of unreadSenders" :key="unreadSender.id"
                                                style="cursor: pointer;"
                                                @click="open_chat(unreadSender), selectRow(unreadSender.id)"
                                                :class="{ 'table-active': selectedRow === unreadSender.id }">
                                                <td style="background-color: #E9E7E6;">
                                                    <div class="user-photo">
                                                        <img :src="unreadSender.photo" alt="" style="width: 25px;">
                                                    </div>
                                                </td>
                                                <td style=" background-color: #E9E7E6;">{{ unreadSender.username }}</td>
                                            </tr>
                                        </tbody>
                                    </table>
                                </div>

                                <!-- 关注列表 -->
                                <div class="container tab-pane fade" id="follows"
                                    style="margin-top: 10px; overflow-y: auto;">
                                    <table class="table table-sm table-hover table-borderless table-active-bg">
                                        <tbody>
                                            <tr v-for="follower of followers" :key="follower.id"
                                                style="cursor: pointer;"
                                                @click="open_chat(follower), selectRow(follower.id)"
                                                :class="{ 'table-active': selectedRow === follower.id }">
                                                <td style="background-color: #E9E7E6;">
                                                    <div class="user-photo">
                                                        <img :src="follower.photo" alt="" style="width: 25px;">
                                                    </div>
                                                </td>
                                                <td style=" background-color: #E9E7E6;">{{ follower.username }}</td>
                                            </tr>
                                        </tbody>
                                    </table>
                                </div>

                                <!-- 粉丝列表 -->
                                <div class="container tab-pane fade" id="fans"
                                    style="margin-top: 10px; overflow-y: auto">
                                    <table class="table table-sm table-hover table-borderless">
                                        <tbody>
                                            <tr v-for="fan of fans" :key="fan.id" style="cursor: pointer;"
                                                @click="open_chat(fan), selectRow(fan.id)"
                                                :class="{ 'table-active': selectedRow === fan.id }">
                                                <td style=" background-color: #E9E7E6;">
                                                    <div class="user-photo">
                                                        <img :src="fan.photo" alt="" style="width: 25px;">
                                                    </div>
                                                </td>
                                                <td style=" background-color: #E9E7E6;">{{ fan.username }}</td>
                                            </tr>
                                        </tbody>
                                    </table>
                                </div>

                            </div>
                        </div>
                    </div>
                </div>

                <div class="col-8">
                    <div style="text-align: center; height:36px; width:100%;">
                        <span style="font-weight: bolder; font-size: large;">{{ chatterInfo.username }}</span>
                        <button type="button" class="btn-close float-end" aria-label="Close"
                            @click="click_close_btn"></button>
                    </div>

                    <div ref="chatbox" class="card"
                        style="height: 500px; width: 98%; overflow-y: auto; margin: auto 1%; border: none; background-color: #F5F5F5;">
                        <div class="message-row" v-for="message of messages" :key="message.id"
                            :class="$store.state.account.id == message.senderId ? 'message-right' : 'message-left'"
                            style="margin-top: 5px; height:fit-content; width: max-content; display: flex;">
                            <img :src="chatterInfo.photo" alt="" v-if="chatterInfo.id == message.senderId"
                                style="width: 50px; height: 50px; margin-top: 0px; border-radius: 50%; margin-left:5px; margin-right: 5px;">
                            <div class="text-and-time"
                                style="height: fit-content; width: fit-content; text-align: right; margin-top: 10px">
                                <div class="message-text-box" style="height: fit-content; width: 100%;">
                                    <div class="message-text"
                                        style="height: fit-content; min-height: 30px; width:fit-content; max-width: 400px; word-wrap: break-word; text-align: left;"
                                        :class="$store.state.account.id == message.senderId ? 'text_right' : 'text_left'">
                                        {{ message.content }}
                                    </div>
                                </div>
                                <div class="time" style="clear: both;"
                                    :class="$store.state.account.id == message.senderId ? 'time_right' : 'time_left'">
                                    {{ message.sendTime }}
                                </div>
                            </div>
                            <img :src="$store.state.account.photo" alt=""
                                v-if="$store.state.account.id == message.senderId"
                                style="width: 50px; height: 50px; margin-top: 0px; border-radius: 50%; margin-left: 5px; margin-right: 5px;">
                        </div>
                    </div>

                    <hr class="custom-divider" />

                    <form @submit.prevent="sendMessage" style="height: 108px; width: 100%; margin-top: 20px;"
                        v-show="ischatting">
                        <textarea v-model="msg" type="text" class="form-control" id="msg"
                            style="border: none; outline: none; height: 100%;" placeholder="请输入要发送的内容"></textarea>
                        <button type="submit" class="btn btn-primary float-end" style="margin-top: 15px;">
                            发送
                        </button>
                    </form>

                </div>
            </div>
        </div>
    </div>

</template>

<script>
import { useStore } from 'vuex'
import { ref, onMounted, onUnmounted, nextTick } from 'vue'
import $ from 'jquery'
import router from '@/router/index'
import { Toast } from 'bootstrap'

export default {
    components: {
    },
    data() {
        return {
            activeTab: 0,
            selectedRow: null,
        }
    },
    methods: {
        setActiveTab(index) {
            this.activeTab = index;
        },
        selectRow(index) {
            this.selectedRow = index;
        },
    },

    setup() {
        const store = useStore();
        const ischatting = ref(false);
        const reminderContent = ref('');
        const toastElement = ref(null);

        const followers = ref([]);
        const fans = ref([]);
        const messages = ref([]);
        const chatterInfo = ref({
            id: "",
            username: "",
            photo: "",
            email: "",
            is_admin: false,
        });
        const unreadSenders = ref([]);
        const numUnreadMessage = ref(null);

        let msg = ref("");

        const followersList = () => {
            $.ajax({
                url: 'http://127.0.0.1:3000/friendship/followers/',
                type: 'get',
                headers: {
                    Authorization: "Bearer " + store.state.account.token,
                },
                data: {
                    user_id: store.state.account.id,
                },
                success(resp) {
                    followers.value = JSON.parse(resp).followers;
                    // numFollow.value = JSON.parse(resp).numFollow;
                }
            })
        };
        followersList();

        const fansList = () => {
            $.ajax({
                url: 'http://127.0.0.1:3000/friendship/fans/',
                type: 'get',
                headers: {
                    Authorization: "Bearer " + store.state.account.token,
                },
                data: {
                    follow_id: store.state.account.id,
                },
                success(resp) {
                    fans.value = JSON.parse(resp).fans;
                    // numFan.value = JSON.parse(resp).numFan;
                }
            })
        };
        fansList();

        const getMessageList = (user) => { //获取最新消息列表时，同时把所有信息标为已读
            $.ajax({
                url: 'http://127.0.0.1:3000/chat/getlist/',
                type: 'get',
                headers: {
                    Authorization: "Bearer " + store.state.account.token,
                },
                async: false,
                data: {
                    receiver_id: user.id,
                },
                success(resp) {
                    messages.value = resp;
                }
            })
            scrollToBottom();
            readMessage(user);
        }

        const open_chat = (user) => { //点击一个用户打开对话框时，一方面把用户信息存入localstorage，同时更新chat.status，并且获取最新消息列表和未读消息列表
            ischatting.value = true;
            localStorage.setItem("chatter_info", JSON.stringify({
                id: user.id,
                username: user.username,
                photo: user.photo,
                email: user.email,
                is_admin: user.is_admin,
            }));
            chatterInfo.value = JSON.parse(localStorage.getItem("chatter_info"));
            store.commit("updateStatus", user.id); //每次点开和chatter的对话，就要更新当前对话界面的id来判断当前是在和谁说话
            getMessageList(user);
            getUnreadSenderList();
        }

        const sendMessage = () => {
            $.ajax({
                url: 'http://127.0.0.1:3000/chat/sendmessage/',
                type: 'post',
                headers: {
                    Authorization: "Bearer " + store.state.account.token,
                },
                async: false,
                data: {
                    receiver_id: chatterInfo.value.id,
                    content: msg.value,
                },
                success(resp) {
                    if (resp.error_message === 'success') {
                        store.state.chat.socket.send(JSON.stringify({
                            event: "send-message",
                            chatter_id: chatterInfo.value.id,
                        }))
                    }
                }
            })
            msg.value = "";
            getMessageList(chatterInfo.value);
        }

        const readMessage = (user) => {
            $.ajax({
                url: 'http://127.0.0.1:3000/chat/read/',
                type: 'post',
                headers: {
                    Authorization: "Bearer " + store.state.account.token,
                },
                async: false,
                data: {
                    sender_id: user.id,
                },
            })
        }

        const getUnreadSenderList = () => {
            $.ajax({
                url: 'http://127.0.0.1:3000/chat/getunreadlist/',
                type: 'get',
                headers: {
                    Authorization: "Bearer " + store.state.account.token,
                },
                async: false,
                success(resp) {
                    numUnreadMessage.value = JSON.parse(resp).num_unread_messages;
                    unreadSenders.value = JSON.parse(resp).unread_senders;
                }
            })
        }

        const click_close_btn = () => {
            router.go(-1);
        }

        let socket = null;
        const socketUrl = `ws://127.0.0.1:3000/websocket/${store.state.account.token}/`
        onMounted(() => {
            socket = new WebSocket(socketUrl);

            socket.onopen = () => {
                console.log("connected!");
                store.commit("updateSocket", socket);
                getUnreadSenderList();
            }

            socket.onmessage = msg => {
                const data = JSON.parse(msg.data);
                // console.log(data);
                if (data.event === 'receive-message') {
                    if (store.state.chat.status == data.sender_id) { //如果接收者恰好在当前对话，则刷新消息列表，于是变为已读
                        getMessageList(chatterInfo.value);
                    } else { //否则，弹窗提示，默认未读，同时查询未读消息
                        showToast(data.sender_username);
                        getUnreadSenderList();
                    }
                }
            }

            socket.onclose = () => {
                console.log("disconnected!");
            }

            scrollToBottom()
        });
        onUnmounted(() => {
            socket.close();
            store.commit("updateStatus", '');
        })

        const chatbox = ref(null);
        const scrollToBottom = () => { //这个函数能让滚动条默认最底端
            nextTick(() => {
                const chatElement = chatbox.value;
                if (chatElement) {
                    chatElement.scrollTop = chatElement.scrollHeight;
                }
            })
        }

        const showToast = message => {
            reminderContent.value = message + "发来了一条新消息";
            const toastInstance = new Toast(toastElement.value);
            toastInstance.show();
        }

        return {
            followers,
            fans,
            messages,
            unreadSenders,
            msg,
            chatterInfo,
            click_close_btn,
            sendMessage,
            open_chat,
            chatbox,
            ischatting,
            toastElement,
            reminderContent,
            numUnreadMessage
        }
    },

}
</script>

<style scoped>
.custom-divider {
    border: 1px solid black;
    margin: 5px auto;
}

.sendmsg :focus {
    outline: 0;
}

.message-left {
    align-self: flex-start;
}

.message-right {
    align-self: flex-end;
}

.text_left {
    background-color: #FFFFFF;
    float: left;
}

.text_right {
    background-color: #95EC69;
    float: right;
}

.time_left {
    font-size: smaller;
    float: left;
}

.time_right {
    font-size: smaller;
    float: right;
}

.selectedRow {
    background-color: #C4C4C4;
}
</style>