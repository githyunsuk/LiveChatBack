package com.jhs.chat.controller;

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
    public String sendMessage(String message){
        log.info("Message : {}", message);

        return message;
    }
}
