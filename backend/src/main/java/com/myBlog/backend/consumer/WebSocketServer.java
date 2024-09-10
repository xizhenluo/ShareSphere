package com.myBlog.backend.consumer;

import com.alibaba.fastjson2.JSONObject;
import com.myBlog.backend.consumer.utils.JwtAuthentication;
import com.myBlog.backend.mapper.UserMapper;
import com.myBlog.backend.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.websocket.*;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

@Component
@ServerEndpoint("/websocket/{token}")  // 注意不要以'/'结尾
public class WebSocketServer {

    public final static ConcurrentHashMap<Integer, WebSocketServer> users = new ConcurrentHashMap<>(); // 注意，final类型的引用类型不能更改引用（指针），但可以更改引用指向的内容
    private User user;
    private Session session = null; //这个session不是验证用的那个session

    private static UserMapper userMapper;

    @Autowired
    public void setUserMapper(UserMapper userMapper) {
        WebSocketServer.userMapper = userMapper;
    }

    @OnOpen
    public void onOpen(Session session, @PathParam("token") String token) throws IOException {
        // 建立连接
        this.session = session;
        System.out.println("connected!");
        Integer userId = JwtAuthentication.getUserId(token);
        this.user = userMapper.selectById(userId);
        if (user != null) {
            users.put(userId, this);
        } else {
            this.session.close();
        }
        System.out.println(users);
    }

    @OnClose
    public void onClose() {
        // 关闭链接
        System.out.println("disconnected!");
        if (this.user != null) {
            users.remove(this.user.getId());
        }
    }

    @OnMessage
    public void onMessage(String message, Session session) {
        // 从Client接收消息
        System.out.println("receive message!");
        JSONObject data = JSONObject.parseObject(message);
        String event = data.getString("event");
//        if ("start-chatting".equals(event)) { //为了防止event为空导致报异常，反过来写
//            int chatterId = data.getInteger("chatter_id");
//            startChatting(chatterId);
//        } else
//
//        }
        if ("send-message".equals(event)) { //如果收到发送信息的提示，则需要向接收者发送信息
            int chatterId = data.getInteger("chatter_id");
            sendResult(chatterId);
        }
    }

    @OnError
    public void onError(Session session, Throwable error) {
        error.printStackTrace();
    }

    //------------------------------------------------------------------------------------------------------------------

    public void sendMessage(String message) {
        this.session.getAsyncRemote().sendText(message);
    }

//    public void startChatting(int chatterId) {
//        if (users.containsKey(chatterId)) {
//
//        }
//    }

    public void sendResult(int chatterId) { //向接收者发送信息
        JSONObject resp = new JSONObject();
        resp.put("event", "receive-message");
        resp.put("sender_id", user.getId());
        if (users.containsKey(chatterId)) { //如果对方在聊天池里，则发个通知过去
            users.get(chatterId).sendMessage(resp.toJSONString());
        }
    }
}