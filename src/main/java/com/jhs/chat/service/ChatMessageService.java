package com.jhs.chat.service;

import com.jhs.chat.dto.ChatMessageDTO;
import com.jhs.chat.mapper.ChatMessageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ChatMessageService {

    private final ChatMessageMapper chatMessageMapper;

    @Transactional
    public void insertChatMessage(ChatMessageDTO message) {
        chatMessageMapper.insertChatMessage(message);
    }
}
