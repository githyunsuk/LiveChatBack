package com.jhs.chat.controller;

import com.jhs.chat.dto.ChatMessageDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class ChatController {

    @MessageMapping("/send")
    @SendTo("/sub/messages")
    public ChatMessageDTO sendMessage(ChatMessageDTO message){
        log.info("userId : {}, userName : {}, Content : {}, Time : {}", message.getUserId(), message.getUserName(), message.getContent(), message.getSentTime());

        return message;
    }
}
