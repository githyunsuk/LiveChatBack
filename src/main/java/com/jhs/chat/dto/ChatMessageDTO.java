package com.jhs.chat.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ChatMessageDTO {

    private String userId;
    private String userName;
    private String content;
    private LocalDateTime sentTime;

}
