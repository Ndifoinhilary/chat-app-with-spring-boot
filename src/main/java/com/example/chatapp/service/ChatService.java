package com.example.chatapp.service;

import com.example.chatapp.dto.ChatResponse;
import com.example.chatapp.entity.Chat;
import com.example.chatapp.entity.User;
import com.example.chatapp.mapper.ChatMapper;
import com.example.chatapp.repository.ChatRepository;
import com.example.chatapp.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatRepository chatRepository;

    private final ChatMapper chatMapper;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<ChatResponse> getChatsByReceiverId(Authentication authentication) {
        final String userId = authentication.getName();
        return chatRepository.findChatBySenderId(userId).stream()
                .map(c -> chatMapper.toChatResponse(c, userId)).toList();
    }


    public String createChat(String senderId, String receiverId) {
        Optional<Chat> existingChat = chatRepository.findChatBySenderIdAndReceiver(senderId, receiverId);
        if (existingChat.isPresent()) {
            return existingChat.get().getId();
        }

        User sender = userRepository.findUserByPublicId(senderId).orElseThrow(() -> new EntityNotFoundException("User not found"));
        User receiver = userRepository.findUserByPublicId(receiverId).orElseThrow(() -> new EntityNotFoundException("User not found"));

        Chat chat = new Chat();
        chat.setSender(sender);
        chat.setRecipient(receiver);
        chatRepository.save(chat);
        return chat.getId();

    }

}
