package com.example.chatapp.controller;

import com.example.chatapp.dto.MessageRequest;
import com.example.chatapp.dto.MessageResponse;
import com.example.chatapp.service.MessageService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/messages")
@RequiredArgsConstructor
@Tag(name = "Message Controller", description = "Message Controller")
public class MessageController {
    private final MessageService messageService;


    @PostMapping("/save")
    public ResponseEntity<Void> saveMessage(@RequestBody MessageRequest messageRequest) {
        messageService.saveMessage(messageRequest);
        return ResponseEntity.ok().build();
    }


    @GetMapping("/chat/{chatId}")
    public ResponseEntity<List<MessageResponse>> findChatMessages(@PathVariable("chatId") String chatId) {
        List<MessageResponse> messages = messageService.findChatMessages(chatId);
        return ResponseEntity.ok(messages);
    }

    @PatchMapping("/set-messages-to-seen")
    public ResponseEntity<Void> setMessagesToSeen(@RequestParam(name = "chatId") String chatId, Authentication authentication) {
        messageService.setMessagesToSeen(chatId, authentication);
        return ResponseEntity.ok().build();
    }

    @PostMapping(value = "/upload-attachment", consumes = "multipart/form-data")
    public ResponseEntity<Void> uploadAttachment(@RequestParam(name = "chatId") String chatId,
                                                 @Parameter()
                                                 @RequestParam(name = "file") MultipartFile file, Authentication authentication) {
        messageService.uploadMediaMessage(chatId, file, authentication);
        return ResponseEntity.ok().build();
    }

}
