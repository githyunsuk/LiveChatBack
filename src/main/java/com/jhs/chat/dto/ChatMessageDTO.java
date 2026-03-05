package com.jhs.chat.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Builder
public class ChatMessageDTO {

    private int messageId;
    private String userId;
    private String userName;
    private String content;
    private String messageType;
    private String sentAt;

}
