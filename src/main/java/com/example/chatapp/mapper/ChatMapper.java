package com.example.chatapp.mapper;

import com.example.chatapp.dto.ChatResponse;
import com.example.chatapp.entity.Chat;
import org.springframework.stereotype.Service;

@Service
public class ChatMapper {
    public ChatResponse toChatResponse(Chat c, String userId) {
        return ChatResponse.builder()
                .id(c.getId())
                .name(c.getChatName(userId))
                .unreadCount(c.getUnreadMessages(userId))
                .lastMessage(c.getLastMessage())
                .lastMessageTime(c.getLastMessageTime())
                .isRecipientOnline(c.getRecipient().isOnline())
                .senderId(c.getSender().getId())
                .recipientId(c.getRecipient().getId())
                .build();
    }
}
