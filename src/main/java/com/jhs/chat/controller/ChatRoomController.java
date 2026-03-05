package com.jhs.chat.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class ChatRoomController {

    @PostMapping("/api/chat/enter")
    public void ChatRoomEnter() {
        log.info("hi");
    }
}
