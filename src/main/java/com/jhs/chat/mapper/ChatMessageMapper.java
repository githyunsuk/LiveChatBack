package com.jhs.chat.mapper;

import com.jhs.chat.dto.ChatMessageDTO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ChatMessageMapper {

    void insertChatMessage(ChatMessageDTO message);
}
