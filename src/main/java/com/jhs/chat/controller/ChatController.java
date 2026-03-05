package com.jhs.chat.controller;

import com.jhs.chat.dto.ChatMessageDTO;
import com.jhs.chat.service.ChatMessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class ChatController {

    private final ChatMessageService chatMessageService;

    @MessageMapping("/send")
    @SendTo("/sub/messages")
    public ChatMessageDTO sendMessage(ChatMessageDTO message){

        chatMessageService.insertChatMessage(message);

        return message;
    }
}
