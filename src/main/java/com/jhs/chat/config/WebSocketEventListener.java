package com.jhs.chat.config;

import com.jhs.chat.dto.ChatMessageDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
@RequiredArgsConstructor
@Slf4j
public class WebSocketEventListener {

    private final SimpMessageSendingOperations simpMessageSendingOperations;

    @EventListener
    public void handleDisconnect(SessionDisconnectEvent event) {

        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());

        String userName = (String)accessor.getSessionAttributes().get("userName");

        if(userName != null) {
            log.info("퇴장 감지: {}", userName);

            ChatMessageDTO leaveMessage = ChatMessageDTO.builder()
                    .content(userName + "님이 퇴장하셨습니다.")
                    .messageType("SYSTEM")
                    .build();

            simpMessageSendingOperations.convertAndSend("/sub/messages", leaveMessage);
        }
    }
}
