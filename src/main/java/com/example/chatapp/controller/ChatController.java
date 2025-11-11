package com.example.chatapp.controller;


import com.example.chatapp.common.StringResponse;
import com.example.chatapp.dto.ChatResponse;
import com.example.chatapp.service.ChatService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/chats")
@RequiredArgsConstructor
@Tag(name = "Chat", description = "Chat Controller")
public class ChatController {
    private final ChatService chatService;

    @RequestMapping("/create")
    public ResponseEntity<StringResponse> createChat(@RequestParam(name = "senderId") String senderId, @RequestParam(name = "receiverId") String receiverId) {
        var chatId = chatService.createChat(senderId, receiverId);

        StringResponse response = StringResponse.builder()
                .response(chatId)
                .build();
        return ResponseEntity.ok(response);
    }


    @GetMapping("/")
    public ResponseEntity<List<ChatResponse>> getChatsByReceiverId(Authentication authentication) {

        var chats = chatService.getChatsByReceiverId(authentication);
        return ResponseEntity.ok(chats);
    }

}
